package carrentalproject;

import java.util.Scanner;
import java.util.InputMismatchException;
import java.io.IOException;
public class CarRentalProject {
    
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int choice = -1;
        Agency agency = new Agency(100);
        try {
                agency.loadData("rentalData.txt");
                System.out.println("Saved Data Loaded Successfully");
        }
        catch(IOException e){
                System.out.println("File Error :" + e.getMessage());
            }
        catch(Exception e){
                System.out.println("File Error :" + e.getMessage());
            }
        while(choice != 0)
        {
            System.out.println("\n\"Welcome To Our Car Rental Company\"" + 
                    "\n1. Add Car" +
                    "\n2. Register Customer" +
                    "\n3. Rent Car" +
                    "\n4. Return Car" +
                    "\n5. Display All Cars" +
                    "\n6. Display All Customer" +
                    "\n7. Display All Rentals" +
                    "\n8. Search Car By ID" +
                    "\n9. Search Car By Modeal" +
                    "\n10. Search Customer By ID" +
                    "\n11. Search Customer By Name" +
                    "\n12. Search Rental By ID" +
                    "\n13. Search Rental By Customer Name" +
                    "\n14. Search Rental By Car ID" +
                    "\n15. Save Data" + 
                    "\n0. Exit." +
                    "\n\nEnter Your Choice:");
            
            
            try {
                
            choice = input.nextInt();
            
            switch(choice){
                case 0: System.out.println("Exit");break;
                case 1:{ System.out.println("Add Car Selected");
                        System.out.println("\nChoose Car Type:" + 
                        "\n1. Economy Car" +
                        "\n2. SUV Car" +
                        "\n3. Luxury Car");
                        int carType = input.nextInt();
                        input.nextLine();
                        System.out.println("\nEnter Car ID");
                        String carID = input.nextLine();
                        System.out.println("\nEnter Car Model");
                        String model = input.nextLine();
                        Car car;
                        if (carType == 1) {
                        System.out.println("\nEnter Fuel Efficiency:");
                        double fuelEfficiency = input.nextDouble();
                        car = new EconomyCar(carID,model,fuelEfficiency);}
                        else if (carType == 2) {
                        System.out.println("\nNote,Just Write \"True\" or \"False\".\nDoes it Support 4WD:");
                        boolean is4WD = input.nextBoolean();
                        car = new SUV(carID,model,is4WD);}
                        else if (carType == 3) {
                        System.out.println("\nEnter The Horse Power:");
                        int horsepower = input.nextInt();
                        car = new LuxuryCar(carID,model,horsepower);}
                        else {System.out.println("Invalid Choice");
                        break;}
                        if(agency.addCar(car))
                        {
                            System.out.println("Car Added Successfully");
                        }
                        else{System.out.println("Failed To Add Car");}break;
                        }
                case 2:{ input.nextLine();
                         System.out.println("Register Customer Selected");
                         System.out.println("\nEnter Customer ID:");
                         String customerID = input.nextLine();
                         System.out.println("\nEnter Customer Name:");
                         String customerName = input.nextLine();
                         System.out.println("\nEnter Customer Age:");
                         int age = input.nextInt();
                         input.nextLine();
                         System.out.println("\nEnter Customer Phone Number:");
                         String phoneNumber = input.nextLine();
                         Customer customer;
                         customer = new Customer(customerID,customerName,age,phoneNumber);
                         if (agency.addCustomer(customer)) {
                            System.out.println("Customer Registered Successfully!");
                        } else {
                            System.out.println("Failed To Register Customer!");
                        }
                        break;}
                case 3:{ input.nextLine();
                         System.out.println("Rent Car Selected");
                         System.out.println("\nEnter Car ID:");
                         String carID = input.nextLine();
                         System.out.println("\nEnter Customer ID:");
                         String customerID = input.nextLine();
                         System.out.println("\nEnter The Days For Renting:");
                         int days = input.nextInt();
                         input.nextLine();
                         Rental rental = agency.rentCar(carID, customerID, days);
                         System.out.println("Rental Created Successfully!");
                         System.out.println("Total Cost: " + rental.calculateCost());
                         break;}
                case 4:{ input.nextLine();
                         System.out.println("Return Car Selected");
                         System.out.println("\nPlease Enter The Car ID For Return: ");
                         String carID = input.nextLine();
                         agency.returnCar(carID);
                         System.out.println("Car Successfully Returned.");
                         break;}
                case 5:{ System.out.println("Display All Cars Selected");
                         System.out.println("\nDisplaying Cars Now: ");
                         agency.displayAllCars();
                         break;}
                case 6:{ System.out.println("Display All Customer Selected");
                         System.out.println("\nDisplaying Customers Now: ");
                         agency.displayAllCustomers();
                         break;}
                case 7:{ System.out.println("Display All Rentals Selected");
                         System.out.println("\nDisplaying Rentals Now: ");
                         agency.displayAllRentals();
                         System.out.println("Total Rentals: " + Rental.getTotalRentals());
                         break;}
                case 8:{ input.nextLine();
                         System.out.println("Search Car By ID Selected");
                         System.out.println("\nEnter Car ID:");
                         String carID = input.nextLine();
                         Car foundCar = agency.searchCarByID(carID);
                         if (foundCar != null) {
                             System.out.println("Car Found!");
                             System.out.println("Car ID: " + foundCar.getCarID());
                             System.out.println("Model: " + foundCar.getModel());
                             System.out.println("Available: " + foundCar.isAvailable());
                            } 
                         else {
                             System.out.println("Car Not Found.");
                            }
                         break;}
                case 9:{ input.nextLine();
                         System.out.println("Search Car By Model Selected");
                         System.out.println("\nEnter Car Model: ");
                         String model = input.nextLine();
                         Car[] foundCars = agency.searchCarByModel(model);
                         if (foundCars.length > 0) {
                             for(Car car : foundCars){
                                 System.out.println("Car ID :" + car.getCarID());
                                 System.out.println("Model :" + car.getModel());
                                 System.out.println("Available :" + car.isAvailable());
                             }
                         }
                         else {
                             System.out.println("There Is No Cars Registered.");
                         }
                         break;}
                case 10:{ input.nextLine();
                         System.out.println("Search Customer By ID Selected");
                         System.out.println("\nEnter Customer ID:");
                         String customerID = input.nextLine();
                         Customer foundCustomer = agency.searchCustomerByID(customerID);
                         if (foundCustomer != null) {
                             System.out.println("Customer Found!");
                             System.out.println("Customer ID: " + foundCustomer.getCustomerID());
                             System.out.println("Customer Name: " + foundCustomer.getCustomerName());
                             System.out.println("Customer Age: " + foundCustomer.getAge());
                             System.out.println("Customer Phone Number: " + foundCustomer.getPhoneNumber());
                            } 
                         else {
                             System.out.println("Didn't Find Customer.");
                            }
                         break;}
                case 11:{ input.nextLine();
                         System.out.println("Search Customer By Name Selected");
                         System.out.println("\nEnter Customer Name: ");
                         String customerName = input.nextLine();
                         Customer[] foundCustomers = agency.searchCustomerByName(customerName);
                         if (foundCustomers.length > 0) {
                             for(Customer customer : foundCustomers){
                                 System.out.println("Customer Found!");
                                 System.out.println("Customer Name: " + customer.getCustomerName());
                                 System.out.println("Customer ID: " + customer.getCustomerID());
                                 System.out.println("Customer Age: " + customer.getAge());
                                 System.out.println("Customer Phone Number: " + customer.getPhoneNumber());
                             }
                         }
                         else {
                             System.out.println("There Is No Customer With This Name.");
                         }
                         break;}
                case 12:{ input.nextLine();
                         System.out.println("Search Rental By ID Selected");
                         System.out.println("\nEnter Rental ID:");
                         int rentalID = input.nextInt();
                         Rental foundRental = agency.searchRentalByID(rentalID);
                         if (foundRental != null) {
                             System.out.println("Rental Found!");
                             System.out.println(foundRental.toString());
                            } 
                         else {
                             System.out.println("Didn't Find Rental.");
                            }
                         break;}
                case 13:{ input.nextLine();
                         System.out.println("Search Rental By Customer Name Selected");
                         System.out.println("\nPlease Enter The Customer Name For Rental: ");
                         String customerName = input.nextLine();
                         Rental[] foundRentals = agency.searchRentalByCustomerName(customerName);
                         if(foundRentals.length > 0){
                             for(Rental rental : foundRentals){
                                 System.out.println(rental.toString());
                             }
                         }
                         else {
                             System.out.println("There Are No Rentals Listed For This Name.");
                         }
                         break;}
                case 14:{ input.nextLine();
                         System.out.println("Search Rental By Car ID Selected");
                         System.out.println("\nPlease Enter The Car ID For Rental: ");
                         String carID = input.nextLine();
                         Rental[] foundRentals = agency.searchRentalByCarID(carID);
                         if(foundRentals.length > 0){
                             for(Rental rental : foundRentals){
                                 System.out.println(rental.toString());
                             }
                         }
                         else {
                             System.out.println("There Are No Rentals Listed For This Car ID.");
                         }
                         break;}
                case 15:{ System.out.println("Save Data Selected");
                         agency.saveData("rentalData.txt");
                         System.out.println("Data Successfully Saved.");
                         break;}
                default:System.out.println("Invalid Choice");break;
            }
            }
            catch(InputMismatchException e)
                    {
                    System.out.println("Invalid Input");
                    input.nextLine();
                    }   
            catch(IllegalArgumentException e)
            {
                System.out.println("Invalid Data :" + e.getMessage());
            }
            catch(IllegalStateException e)
            {
                System.out.println("Cannot Complete: " + e.getMessage());
            }
            catch(IOException e)
            {
                System.out.println("File Error :" + e.getMessage());
            }
        }
        
   
    }
}