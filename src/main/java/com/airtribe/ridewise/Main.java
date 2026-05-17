package com.airtribe.ridewise;

import com.airtribe.ridewise.exception.NoDriverAvailableException;
import com.airtribe.ridewise.exception.RideNotFoundException;
import com.airtribe.ridewise.exception.RiderNotFoundException;
import com.airtribe.ridewise.model.Driver;
import com.airtribe.ridewise.model.Ride;
import com.airtribe.ridewise.model.Rider;
import com.airtribe.ridewise.model.VehicleType;
import com.airtribe.ridewise.service.DriverService;
import com.airtribe.ridewise.service.RideService;
import com.airtribe.ridewise.service.RiderService;
import com.airtribe.ridewise.strategy.DefaultFareStrategy;
import com.airtribe.ridewise.strategy.NearestDriverStrategy;
import com.airtribe.ridewise.util.IdGenerator;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        RiderService riderService =
                new RiderService();

        DriverService driverService =
                new DriverService();

        RideService rideService =
                new RideService(
                        driverService,
                        new NearestDriverStrategy(),
                        new DefaultFareStrategy()
                );

        while (true) {

            System.out.println("\n===== RideWise Menu =====");

            System.out.println("1. Add Rider");
            System.out.println("2. Add Driver");
            System.out.println("3. View Available Drivers");
            System.out.println("4. Request Ride");
            System.out.println("5. Complete Ride");
            System.out.println("6. View Rides");
            System.out.println("7. Exit");

            System.out.print("Choose option: ");

            int choice = scanner.nextInt();

            scanner.nextLine();

            try {

                switch (choice) {

                    case 1 -> {

                        System.out.print("Enter Rider Name: ");

                        String name =
                                scanner.nextLine();

                        System.out.print(
                                "Enter Rider Location: "
                        );

                        double location =
                                scanner.nextDouble();

                        Rider rider =
                                new Rider(
                                        IdGenerator.generateId(),
                                        name,
                                        location
                                );

                        riderService.registerRider(rider);

                        System.out.println(
                                "Rider Added: " + rider
                        );
                    }

                    case 2 -> {

                        System.out.print("Enter Driver Name: ");

                        String name =
                                scanner.nextLine();

                        System.out.print(
                                "Enter Driver Location: "
                        );

                        double location =
                                scanner.nextDouble();

                        System.out.println(
                                "Select Vehicle Type:"
                        );

                        System.out.println("1. BIKE");
                        System.out.println("2. AUTO");
                        System.out.println("3. CAR");

                        int vehicleChoice =
                                scanner.nextInt();

                        VehicleType vehicleType =
                                switch (vehicleChoice) {

                                    case 1 -> VehicleType.BIKE;
                                    case 2 -> VehicleType.AUTO;
                                    default -> VehicleType.CAR;
                                };

                        Driver driver =
                                new Driver(
                                        IdGenerator.generateId(),
                                        name,
                                        location,
                                        vehicleType
                                );

                        driverService.registerDriver(driver);

                        System.out.println(
                                "Driver Added: " + driver
                        );
                    }

                    case 3 -> {

                        System.out.println(
                                "\nAvailable Drivers:"
                        );

                        for (Driver driver :
                                driverService.getAvailableDrivers()) {

                            System.out.println(driver);
                        }
                    }

                    case 4 -> {

                        System.out.print(
                                "Enter Rider Id: "
                        );

                        String riderId =
                                scanner.nextLine();

                        Rider rider =
                                riderService.getRiderById(
                                        riderId
                                );

                        System.out.print(
                                "Enter Ride Distance: "
                        );

                        double distance =
                                scanner.nextDouble();

                        Ride ride =
                                rideService.requestRide(
                                        rider,
                                        distance
                                );

                        System.out.println(
                                "Ride Booked Successfully!"
                        );

                        System.out.println(ride);
                    }

                    case 5 -> {

                        System.out.print(
                                "Enter Ride Id: "
                        );

                        String rideId =
                                scanner.nextLine();

                        rideService.completeRide(
                                rideId
                        );

                        System.out.println(
                                "Ride Completed Successfully!"
                        );
                    }

                    case 6 -> {

                        System.out.println(
                                "\nAll Rides:"
                        );

                        for (Ride ride :
                                rideService.getAllRides()) {

                            System.out.println(ride);
                        }
                    }

                    case 7 -> {

                        System.out.println(
                                "Exiting RideWise..."
                        );

                        return;
                    }

                    default -> System.out.println(
                            "Invalid choice."
                    );
                }

            } catch (
                    RiderNotFoundException
                    | NoDriverAvailableException
                    | RideNotFoundException
                    | IllegalArgumentException ex
            ) {

                System.out.println(
                        "Error: " + ex.getMessage()
                );
            }
        }
    }
}