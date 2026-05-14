package com.service;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.entity.Driver;
import com.exception.DatabaseOperationException;
import com.exception.DriverNotFoundException;
import com.exception.InvalidDriverDataException;
import com.util.DatabaseConnection;

public class DriverService {
	// Helper method
	private static Driver mapDriver(ResultSet rs) throws SQLException {
		Driver driver = new Driver();
		driver.setDriverId(rs.getInt("driver_id"));
		driver.setDriverName(rs.getString("driver_name"));
		driver.setCategory(rs.getString("category"));
		driver.setTotalDistance(rs.getInt("total_distance"));

		return driver;
	}

	// Add Driver
	public static String addDriver(int driverId, String driverName, String category, int totalDistance) {

		// 1. Basic Validations
		if (driverName == null || driverName.isBlank()) {
			throw new InvalidDriverDataException("Driver name or category cannot be null or blank");
		}

		if (category == null || category.isBlank()) {
			throw new InvalidDriverDataException("Category cannot be null or blank");
		}

		if (driverId <= 0) {
			throw new InvalidDriverDataException("Driver ID must be greater than 0");

		}

		if (totalDistance < 0) {
			throw new InvalidDriverDataException("Total distance cannot be negative");
		}

		// 2. Normalize Category
		String finalCategory = Driver.normalizeCategory(category);
		if (finalCategory == null) {
			throw new InvalidDriverDataException("Invalid category");
		}

		String insertQuery = "INSERT INTO driver (driver_id, driver_name, category, total_distance) VALUES (?,?,?,?)";
		String selectQuery = "SELECT 1 FROM driver WHERE driver_id = ?";

		// 3. DB Operations using try-with-resources
		try (Connection conn = DatabaseConnection.getConnection();
				PreparedStatement selectPs = conn.prepareStatement(selectQuery);
				PreparedStatement insertPs = conn.prepareStatement(insertQuery)) {

			// Check duplicate
			selectPs.setInt(1, driverId);
			try (ResultSet rs = selectPs.executeQuery()) {
				if (rs.next()) {
					throw new InvalidDriverDataException("Duplicate ID value");
				}
			}

			// Insert
			insertPs.setInt(1, driverId);
			insertPs.setString(2, driverName.trim());
			insertPs.setString(3, finalCategory);
			insertPs.setInt(4, totalDistance);

			int rows = insertPs.executeUpdate();

			if (rows > 0) {
				return "Driver added successfully";
			} else {
				throw new InvalidDriverDataException("Failed to add driver");
			}

		} catch (SQLException e) {
			throw new DatabaseOperationException(e.getMessage());
		}
	}

	// Count Drivers By Category
	public static int countDriversByCategory(String category) {

		String finalCategory = Driver.normalizeCategory(category);

		if (finalCategory == null) {
			throw new InvalidDriverDataException("Invalid category");
		}

		String query = "SELECT COUNT(*) from driver WHERE category=?";
		try (Connection connection = DatabaseConnection.getConnection();
				PreparedStatement preparedStatement = connection.prepareStatement(query);) {
			preparedStatement.setString(1, finalCategory);
			try (ResultSet rs = preparedStatement.executeQuery();) {
				if (rs.next()) {
					return rs.getInt(1);
				}
			}
		} catch (SQLException e) {
			throw new DatabaseOperationException(e.getMessage());
		}

		return 0;
	}

	// Delete Driver
	public static String deleteDriver(int driverId) {

		if (driverId <= 0) {
			throw new InvalidDriverDataException("Driver id must be greater than 0");
		}

		String query = "DELETE FROM driver WHERE driver_id=?";
		try (Connection connection = DatabaseConnection.getConnection();
				PreparedStatement preparedStatement = connection.prepareStatement(query);) {
			preparedStatement.setInt(1, driverId);

			int rows = preparedStatement.executeUpdate();
			if (rows == 0) {
				throw new DriverNotFoundException("Driver not found");
			} else {
				return "Driver deleted successfully";
			}

		} catch (SQLException e) {
			throw new DatabaseOperationException(e.getMessage());
		}

	}

	// Driver with maximum Distance
	public static Driver driverWithMaximumDistance() {

		String query = "SELECT driver_id, driver_name, category, total_distance FROM driver ORDER BY total_distance DESC LIMIT 1";

		try (Connection connection = DatabaseConnection.getConnection();
				PreparedStatement preparedStatement = connection.prepareStatement(query);
				ResultSet rs = preparedStatement.executeQuery();) {
			if (rs.next()) {
				return mapDriver(rs);
			}
		} catch (SQLException e) {
			throw new DatabaseOperationException(e.getMessage());
		}
		throw new DriverNotFoundException("Driver not found");
	}

	// Update Driver
	public static String updateDriver(int driverId, String driverName, String category, int totalDistance) {
		if (driverName == null || category == null || driverName.isBlank() || category.isBlank()) {
//			return "Driver name or category cannot be null or blank";
			throw new InvalidDriverDataException("Driver name or category cannot be null or blank");
		}

		if (totalDistance < 0) {
			throw new InvalidDriverDataException("Total distance cannot be negative");
		}

		if (driverId <= 0) {
			throw new InvalidDriverDataException("Driver id must be greater than 0");
		}
		int rows = 0;
		String query = "UPDATE driver SET driver_name=?, category=?, total_distance=? WHERE driver_id=?";
		String finalCategory = Driver.normalizeCategory(category);
		if (finalCategory == null) {
			throw new InvalidDriverDataException("Invalid category");
		}
		try (Connection connection = DatabaseConnection.getConnection();
				PreparedStatement preparedStatement = connection.prepareStatement(query);) {
			preparedStatement.setString(1, driverName.trim());
			preparedStatement.setString(2, finalCategory);
			preparedStatement.setInt(3, totalDistance);
			preparedStatement.setInt(4, driverId);
			rows = preparedStatement.executeUpdate();

		} catch (SQLException e) {
			throw new DatabaseOperationException(e.getMessage());
		}

		if (rows == 0) {
			throw new DriverNotFoundException("Driver not found");
		} else {
			return "Driver updated successfully";
		}
	}

	// View Driver By Id
	public static Driver viewDriverById(int driverId) {

		if (driverId <= 0) {
			throw new InvalidDriverDataException("Driver Id must be greater than 0");
		}

		String query = "Select driver_id, driver_name, category, total_distance from driver where driver_id=?";
		try (Connection connection = DatabaseConnection.getConnection();
				PreparedStatement preparedStatement = connection.prepareStatement(query);) {
			preparedStatement.setInt(1, driverId);

			try (ResultSet rs = preparedStatement.executeQuery();) {

				if (rs.next()) {
					return mapDriver(rs);
				}
			}
		} catch (SQLException e) {
			throw new DatabaseOperationException(e.getMessage());
		}
		throw new DriverNotFoundException("Driver not found");
	}

	// View Drivers By Category
	public static List<Driver> viewDriversByCategory(String category) {

		if (category == null || category.isBlank()) {
			throw new InvalidDriverDataException("Category cannot be null or blank");

		}

		String normalized = category.trim().toLowerCase();
		List<Driver> driversList = new ArrayList<>();

		String query = "Select driver_id, driver_name, category, total_distance from driver where LOWER(category)=?";

		try (Connection connection = DatabaseConnection.getConnection();
				PreparedStatement preparedStatement = connection.prepareStatement(query);) {

			preparedStatement.setString(1, normalized);

			try (ResultSet rs = preparedStatement.executeQuery();) {
				while (rs.next()) {
					Driver mappedDriver = mapDriver(rs);
					driversList.add(mappedDriver);
				}
			}
		} catch (SQLException e) {
			throw new DatabaseOperationException(e.getMessage());
		}
		return driversList;
	}
}
