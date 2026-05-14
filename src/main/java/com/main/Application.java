package com.main;

import java.util.List;
import java.util.Scanner;

import com.entity.Driver;
import com.exception.DatabaseOperationException;
import com.exception.DriverNotFoundException;
import com.exception.InvalidDriverDataException;
import com.service.DriverService;

public class Application {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		boolean isRunning = true;

		System.out.println("===== DRIVER MANAGEMENT SYSTEM =====");

		while (isRunning) {
			System.out.println("\nChoose an option:");
			System.out.println("1. Add Driver");
			System.out.println("2. View Driver By ID");
			System.out.println("3. Update Driver");
			System.out.println("4. Delete Driver");
			System.out.println("5. Count Drivers By Category");
			System.out.println("6. View Drivers By Category");
			System.out.println("7. Driver With Maximum Distance");
			System.out.println("8. Exit");

			System.out.print("Enter your choice: ");

			int choice = sc.nextInt();

			try {

				switch (choice) {

				// Add Driver
				case 1:

					System.out.print("Enter Driver ID: ");
					int addId = sc.nextInt();

					System.out.print("Enter Driver Name: ");
					String addName = sc.next();

					System.out.print("Enter Driver Category: ");
					String addCategory = sc.next();

					System.out.print("Enter Total Distance: ");
					int addDistance = sc.nextInt();

					String addResult = DriverService.addDriver(addId, addName, addCategory, addDistance);

					System.out.println(addResult);
					break;

				// View Driver By ID
				case 2:

					System.out.print("Enter Driver ID: ");
					int viewId = sc.nextInt();

					Driver driver = DriverService.viewDriverById(viewId);

					System.out.println(driver);

					break;

				// Update Driver
				case 3:

					System.out.print("Enter Driver ID: ");
					int updateId = sc.nextInt();

					System.out.print("Enter New Driver Name: ");
					String updateName = sc.next();

					System.out.print("Enter New Category: ");
					String updateCategory = sc.next();

					System.out.print("Enter New Total Distance: ");
					int updateDistance = sc.nextInt();

					String updateResult = DriverService.updateDriver(updateId, updateName, updateCategory,
							updateDistance);

					System.out.println(updateResult);

					break;

				// Delete Driver
				case 4:

					System.out.print("Enter Driver ID: ");
					int deleteId = sc.nextInt();

					String deleteResult = DriverService.deleteDriver(deleteId);

					System.out.println(deleteResult);

					break;

				// Count Drivers By Category
				case 5:

					System.out.print("Enter Category: ");
					String countCategory = sc.next();

					int count = DriverService.countDriversByCategory(countCategory);

					System.out.println("Total Drivers: " + count);

					break;

				// View Drivers By Category
				case 6:

					System.out.print("Enter Category: ");
					String viewCategory = sc.next();

					List<Driver> drivers = DriverService.viewDriversByCategory(viewCategory);

					if (drivers.isEmpty()) {
						System.out.println("No drivers found");
					} else {
						for (Driver d : drivers) {
							System.out.println(d);
						}
					}

					break;

				// Driver With Maximum Distance
				case 7:

					Driver maxDriver = DriverService.driverWithMaximumDistance();

					System.out.println(maxDriver);

					break;

				// Exit
				case 8:

					isRunning = false;
					System.out.println("Application Closed");

					break;

				default:
					System.out.println("Invalid Choice");
				}

			} catch (InvalidDriverDataException e) {

				System.out.println("Validation Error: " + e.getMessage());

			} catch (DriverNotFoundException e) {

				System.out.println("Driver Error: " + e.getMessage());

			} catch (DatabaseOperationException e) {

				System.out.println("Database Error: " + e.getMessage());

			} catch (Exception e) {

				System.out.println("Unexpected Error: " + e.getMessage());
			}
		}

		sc.close();
	}
}