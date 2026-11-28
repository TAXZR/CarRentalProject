package carrentalproject;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class Agency {

    //المتغيرات
    private static final String agencyName = "TU CarRental";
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
 HEAD
    
    //قيت اسم الوكالة
   public static String getName (){
   return name;
   } 
   
   // البحث عن السياره
   public Car searchCarByID (String id){
    for (int i = 0; i < carCount; i++){
        if (cars[i].getCarID().equals(id)){
        return cars[i];
        }
   }
      return null;
  }
    
   // البحث عن العميل 
    public Customer searchCustomerByID (String id){
    for (int i = 0; i < customerCount; i++){
        if (customers[i].getCustomerId().equals(id)){
        return customers[i];
        }
   }
      return null;
  }
  
   // اضافه سياره 
   public boolean addCar (Car car){
       if (car == null) {
        return false;
       }
   
       if (searchCarByID(car.getCarID()) != null) {
        return false;
       }
       
       if (carCount == cars.length){
       return false;
       }
       
       cars[carCount] = car;
       carCount++;
       
       return true;
   }
    
// اضافه عميل 


    //دوال الستاتك
    public static String getAgencyName() {
        return agencyName;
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

ccafa408ce9d1cdd576d103f97cfd580014d3cf6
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
    public Car searchCarByID(String carID) {
        for (int i = 0; i < carCount; i++) {
            if (cars[i].getCarID().equals(carID)) {
                return cars[i];
            }
        }
        return null;
    }

HEAD
    return true;
}
    
    public void searchCarByModel(String model) {
    boolean found = false;

    for (int i = 0; i < carCount; i++) {
        if (cars[i].getModel().equalsIgnoreCase(model)) {
            System.out.println(cars[i]);
            found = true;
        }
    }

    if (!found) {
        System.out.println("No cars found with this model.");
    }
}
    
    public void searchCustomerByName(String name) {
    boolean found = false;

    for (int i = 0; i < customerCount; i++) {
        if (customers[i].getName().equalsIgnoreCase(name)) {
            System.out.println(customers[i]);
            found = true;
        }
    }

    if (!found) {
        System.out.println("No customers found with this name.");
    }
}
    

    public Customer searchCustomerByID(String customerID) {
        for (int i = 0; i < customerCount; i++) {
            if (customers[i].getCustomerID().equals(customerID)) {
                return customers[i];
            }
        }
        return null;
    }

    public Rental searchRentalByID(int rentalID) {
        for (int i = 0; i < rentalCount; i++) {
            if (rentals[i].getRentalID() == rentalID) {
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

        Car[] foundCars = new Car[count];
        int index = 0;
        for (int i = 0; i < carCount; i++) {
            if (cars[i].getModel().equalsIgnoreCase(model)) {
                foundCars[index] = cars[i];
                index++;
            }
        }
        return foundCars;
    }

    public Customer[] searchCustomerByName(String customerName) {
        int count = 0;
        for (int i = 0; i < customerCount; i++) {
            if (customers[i].getCustomerName().equalsIgnoreCase(customerName)) {
                count++;
            }
        }

        Customer[] foundCustomers = new Customer[count];
        int index = 0;
        for (int i = 0; i < customerCount; i++) {
            if (customers[i].getCustomerName().equalsIgnoreCase(customerName)) {
                foundCustomers[index] = customers[i];
                index++;
            }
        }
        return foundCustomers;
    }

    public Rental[] searchRentalByCustomerName(String customerName) {
        int count = 0;
        for (int i = 0; i < rentalCount; i++) {
            if (rentals[i].getCustomer().getCustomerName().equalsIgnoreCase(customerName)) {
                count++;
            }
        }

        Rental[] foundRentals = new Rental[count];
        int index = 0;
        for (int i = 0; i < rentalCount; i++) {
            if (rentals[i].getCustomer().getCustomerName().equalsIgnoreCase(customerName)) {
                foundRentals[index] = rentals[i];
                index++;
            }
        }
        return foundRentals;
    }

    public Rental[] searchRentalByCarID(String carID) {
        int count = 0;
        for (int i = 0; i < rentalCount; i++) {
            if (rentals[i].getCar().getCarID().equals(carID)) {
                count++;
            }
        }

        Rental[] foundRentals = new Rental[count];
        int index = 0;
        for (int i = 0; i < rentalCount; i++) {
            if (rentals[i].getCar().getCarID().equals(carID)) {
                foundRentals[index] = rentals[i];
                index++;
            }
        }
        return foundRentals;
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
                    EconomyCar economyCar = (EconomyCar) car;
                    writer.write("Economy\n");
                    writer.write(economyCar.getFuelEfficiency() + "\n");
                } else if (car instanceof SUV) {
                    SUV suv = (SUV) car;
                    writer.write("SUV\n");
                    writer.write(suv.is4WD() + "\n");
                } else if (car instanceof LuxuryCar) {
                    LuxuryCar luxuryCar = (LuxuryCar) car;
                    writer.write("Luxury\n");
                    writer.write(luxuryCar.getHorsepower() + "\n");
                }

                writer.write(car.isAvailable() + "\n");
            }

            writer.write(customerCount + "\n");
            for (int i = 0; i < customerCount; i++) {
                Customer customer = customers[i];
                writer.write(customer.getCustomerID() + "\n");
                writer.write(customer.getCustomerName() + "\n");
                writer.write(customer.getAge() + "\n");
                writer.write(customer.getPhoneNumber() + "\n");
            }

            writer.write(rentalCount + "\n");
            for (int i = 0; i < rentalCount; i++) {
                Rental rental = rentals[i];
                writer.write(rental.getCar().getCarID() + "\n");
                writer.write(rental.getCustomer().getCustomerID() + "\n");
                writer.write(rental.getDays() + "\n");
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
            int numCars = input.nextInt();
            input.nextLine();
            for (int i = 0; i < numCars; i++) {
                String carID = input.nextLine();
                String model = input.nextLine();
                String type = input.nextLine();

                Car car = null;
                if (type.equals("Economy")) {
                    double fuelEfficiency = input.nextDouble();
                    input.nextLine();
                    car = new EconomyCar(carID, model, fuelEfficiency);
                } else if (type.equals("SUV")) {
                    boolean is4WD = input.nextBoolean();
                    input.nextLine();
                    car = new SUV(carID, model, is4WD);
                } else if (type.equals("Luxury")) {
                    int horsepower = input.nextInt();
                    input.nextLine();
                    car = new LuxuryCar(carID, model, horsepower);
                }

                boolean available = input.nextBoolean();
                input.nextLine();
                if (!available && car != null) {
                    car.rent();
                }
                addCar(car);
            }

            int numCustomers = input.nextInt();
            input.nextLine();
            for (int i = 0; i < numCustomers; i++) {
                String customerID = input.nextLine();
                String customerName = input.nextLine();
                int age = input.nextInt();
                input.nextLine();
                String phoneNumber = input.nextLine();

                Customer customer = new Customer(customerID, customerName, age, phoneNumber);
                addCustomer(customer);
            }

            int numRentals = input.nextInt();
            input.nextLine();
            for (int i = 0; i < numRentals; i++) {
                String carID = input.nextLine();
                String customerID = input.nextLine();
                int days = input.nextInt();
                input.nextLine();

                Car car = searchCarByID(carID);
                Customer customer = searchCustomerByID(customerID);

                if (car != null && customer != null) {
                    boolean wasAvailable = car.isAvailable();
                    if (!wasAvailable) {
                        car.returnCar();
                    }

                    Rental rental = new Rental(car, customer, days);
                    rentals[rentalCount] = rental;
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
ccafa408ce9d1cdd576d103f97cfd580014d3cf6
}
