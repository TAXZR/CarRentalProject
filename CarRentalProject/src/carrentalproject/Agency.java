package carrentalproject;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class Agency {

    //المتغيرات
    private static final String name = "TU CarRental";
    private Car[] cars;
    private Customer[] customers;
    private Rental[] rentals;
    private int carCount = 0;
    private int customerCount = 0;
    private int rentalCount = 0;

    //الدوال:

    //الكونستركتر
    public Agency(int capacity) {
        if (capacity <= 0) {
            throw new IllegalArgumentException("Capacity must be greater than 0");
        }
        this.cars = new Car[capacity];
        this.customers = new Customer[capacity];
        this.rentals = new Rental[capacity];
    }

    //دوال الستاتك
    public static String getName() {
        return name;
    }

    public static int getTotalRentals() {
        return Rental.getTotalRentals();
    }

    //إضافة سيارة وعميل
    public boolean addCar(Car car) {
        if (car == null || carCount >= cars.length || searchCarByID(car.getCarID()) != null) {
            return false;
        }
        cars[carCount] = car;
        carCount++;
        return true;
    }

    public boolean addCustomer(Customer customer) {
        if (customer == null || customerCount >= customers.length || searchCustomerByID(customer.getCustomerID()) != null) {
            return false;
        }
        customers[customerCount] = customer;
        customerCount++;
        return true;
    }

    //تأجير وإرجاع السيارة
    public Rental rentCar(String carID, String customerID, int days) {
        Car car = searchCarByID(carID);
        Customer customer = searchCustomerByID(customerID);

        if (car == null || customer == null) {
            throw new IllegalArgumentException("Car or customer not found");
        }
        if (rentalCount >= rentals.length) {
            throw new IllegalStateException("Rental records are full");
        }

        Rental rental = new Rental(car, customer, days);
        rentals[rentalCount] = rental;
        rentalCount++;
        return rental;
    }

    public void returnCar(String carID) {
        Car car = searchCarByID(carID);
        if (car == null) {
            throw new IllegalArgumentException("Car not found");
        }
        car.returnCar();
    }

    //دوال البحث
    public Car searchCarByID(String id) {
        for (int i = 0; i < carCount; i++) {
            if (cars[i].getCarID().equals(id)) {
                return cars[i];
            }
        }
        return null;
    }

    public Customer searchCustomerByID(String id) {
        for (int i = 0; i < customerCount; i++) {
            if (customers[i].getCustomerID().equals(id)) {
                return customers[i];
            }
        }
        return null;
    }

    public Rental searchRentalByID(int id) {
        for (int i = 0; i < rentalCount; i++) {
            if (rentals[i].getRentalId() == id) {
                return rentals[i];
            }
        }
        return null;
    }

    public Car[] searchCarByModel(String model) {
        int count = 0;
        for (int i = 0; i < carCount; i++) {
            if (cars[i].getModel().equalsIgnoreCase(model)) {
                count++;
            }
        }

        Car[] found = new Car[count];
        int index = 0;
        for (int i = 0; i < carCount; i++) {
            if (cars[i].getModel().equalsIgnoreCase(model)) {
                found[index] = cars[i];
                index++;
            }
        }
        return found;
    }

    public Customer[] searchCustomerByName(String customerName) {
        int count = 0;
        for (int i = 0; i < customerCount; i++) {
            if (customers[i].getName().equalsIgnoreCase(customerName)) {
                count++;
            }
        }

        Customer[] found = new Customer[count];
        int index = 0;
        for (int i = 0; i < customerCount; i++) {
            if (customers[i].getName().equalsIgnoreCase(customerName)) {
                found[index] = customers[i];
                index++;
            }
        }
        return found;
    }

    public Rental[] searchRentalByCustomerName(String customerName) {
        int count = 0;
        for (int i = 0; i < rentalCount; i++) {
            if (rentals[i].getCustomer().getName().equalsIgnoreCase(customerName)) {
                count++;
            }
        }

        Rental[] found = new Rental[count];
        int index = 0;
        for (int i = 0; i < rentalCount; i++) {
            if (rentals[i].getCustomer().getName().equalsIgnoreCase(customerName)) {
                found[index] = rentals[i];
                index++;
            }
        }
        return found;
    }

    public Rental[] searchRentalByCarID(String carID) {
        int count = 0;
        for (int i = 0; i < rentalCount; i++) {
            if (rentals[i].getCar().getCarID().equals(carID)) {
                count++;
            }
        }

        Rental[] found = new Rental[count];
        int index = 0;
        for (int i = 0; i < rentalCount; i++) {
            if (rentals[i].getCar().getCarID().equals(carID)) {
                found[index] = rentals[i];
                index++;
            }
        }
        return found;
    }

    //دوال العرض
    public void displayAllCars() {
        for (int i = 0; i < carCount; i++) {
            Car car = cars[i];
            String type = "";
            if (car instanceof EconomyCar) {
                type = "EconomyCar";
            } else if (car instanceof SUV) {
                type = "SUV";
            } else if (car instanceof LuxuryCar) {
                type = "LuxuryCar";
            }

            System.out.println("ID: " + car.getCarID()
                    + ", Model: " + car.getModel()
                    + ", Type: " + type
                    + ", Daily rate: " + car.rentalCost()
                    + ", Available: " + car.isAvailable());
        }
    }

    public void displayAllCustomers() {
        for (int i = 0; i < customerCount; i++) {
            System.out.println(customers[i].toString());
        }
    }

    public void displayAllRentals() {
        for (int i = 0; i < rentalCount; i++) {
            System.out.println(rentals[i].toString());
        }
    }

    //للحفظ في الملف
    public void saveData(String fileName) throws IOException {
        FileWriter writer = new FileWriter(fileName);
        try {
            writer.write(carCount + "\n");
            for (int i = 0; i < carCount; i++) {
                Car car = cars[i];
                writer.write(car.getCarID() + "\n");
                writer.write(car.getModel() + "\n");

                if (car instanceof EconomyCar) {
                    EconomyCar eco = (EconomyCar) car;
                    writer.write("Economy\n");
                    writer.write(eco.getFuelEfficiency() + "\n");
                } else if (car instanceof SUV) {
                    SUV suv = (SUV) car;
                    writer.write("SUV\n");
                    writer.write(suv.is4WD() + "\n");
                } else if (car instanceof LuxuryCar) {
                    LuxuryCar lux = (LuxuryCar) car;
                    writer.write("Luxury\n");
                    writer.write(lux.getHorsePower() + "\n");
                }

                writer.write(car.isAvailable() + "\n");
            }

            writer.write(customerCount + "\n");
            for (int i = 0; i < customerCount; i++) {
                Customer c = customers[i];
                writer.write(c.getCustomerID() + "\n");
                writer.write(c.getName() + "\n");
                writer.write(c.getAge() + "\n");
                writer.write(c.getPhoneNumber() + "\n");
            }

            writer.write(rentalCount + "\n");
            for (int i = 0; i < rentalCount; i++) {
                Rental r = rentals[i];
                writer.write(r.getCar().getCarID() + "\n");
                writer.write(r.getCustomer().getCustomerID() + "\n");
                writer.write(r.getDays() + "\n");
            }
        } finally {
            writer.close();
        }
    }

    //لقراءة البيانات من الملف
    public void loadData(String fileName) throws IOException {
        File file = new File(fileName);
        if (!file.exists()) {
            return;
        }

        carCount = 0;
        customerCount = 0;
        rentalCount = 0;

        Scanner input = new Scanner(file);
        try {
            int numCars = Integer.parseInt(input.nextLine());
            for (int i = 0; i < numCars; i++) {
                String id = input.nextLine();
                String model = input.nextLine();
                String type = input.nextLine();

                Car car = null;
                if (type.equals("Economy")) {
                    double fuel = Double.parseDouble(input.nextLine());
                    car = new EconomyCar(id, model, fuel);
                } else if (type.equals("SUV")) {
                    boolean is4wd = Boolean.parseBoolean(input.nextLine());
                    car = new SUV(id, model, is4wd);
                } else if (type.equals("Luxury")) {
                    int hp = Integer.parseInt(input.nextLine());
                    car = new LuxuryCar(id, model, hp);
                }

                boolean isAvail = Boolean.parseBoolean(input.nextLine());
                if (!isAvail && car != null) {
                    car.rent();
                }
                addCar(car);
            }

            int numCustomers = Integer.parseInt(input.nextLine());
            for (int i = 0; i < numCustomers; i++) {
                String id = input.nextLine();
                String customerName = input.nextLine();
                int age = Integer.parseInt(input.nextLine());
                String phone = input.nextLine();

                Customer c = new Customer(id, customerName, age, phone);
                addCustomer(c);
            }

            int numRentals = Integer.parseInt(input.nextLine());
            for (int i = 0; i < numRentals; i++) {
                String carID = input.nextLine();
                String customerID = input.nextLine();
                int days = Integer.parseInt(input.nextLine());

                Car car = searchCarByID(carID);
                Customer customer = searchCustomerByID(customerID);

                if (car != null && customer != null) {
                    boolean wasAvailable = car.isAvailable();
                    if (!wasAvailable) {
                        car.returnCar();
                    }

                    Rental r = new Rental(car, customer, days);
                    rentals[rentalCount] = r;
                    rentalCount++;

                    if (wasAvailable) {
                        car.returnCar();
                    }
                }
            }
        } finally {
            input.close();
        }
    }
}