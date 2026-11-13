package carrentalproject;

import java.util.Scanner;
public class CarRentalProject {
    
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int choice = -1;
        Agency agency = new Agency("Tabuk Car Rental", 100, 100, 100);
        
        while(choice != 0)
        {
            System.out.println("\"Welcome To Our Car Rental Company\"" + 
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
                        double fuelefficiency = input.nextDouble();
                        car = new EconomyCar(carID,model,fuelefficiency);}
                        else if (carType == 2) {
                        System.out.println("\nNote,Just Write \"True\" or \"False\"\nDoes it Support 4WD:");
                        boolean is4WD = input.nextBoolean();
                        car = new SUV(carID,model,is4WD);}
                        else if (carType == 3) {
                        System.out.println("\nEnter The Horse Power:");
                        int horsepower = input.nextInt();
                        car = new LuxuryCar(carID,model,horsepower);}
                        else {System.out.println("Invalid Choice");
                        break;}
                        agency.addCar(car);
                        }
                case 2:{ System.out.println("Register Customer Selected");break;}
                case 3:{ System.out.println("Rent Car Selected");break;}
                case 4:{ System.out.println("Return Car Selected");break;}
                case 5:{ System.out.println("Display All Cars Selected");break;}
                case 6:{ System.out.println("Display All Customer Selected");break;}
                case 7:{ System.out.println("Display All Rentals Selected");break;}
                case 8:{ System.out.println("Search Car By ID Selected");break;}
                case 9:{ System.out.println("Search Car By Modeal Selected");break;}
                case 10:{ System.out.println("Search Customer By ID Selected");break;}
                case 11:{ System.out.println("Search Customer By Name Selected");break;}
                case 12:{ System.out.println("Search Rental By ID Selected");break;}
                case 13:{ System.out.println("Search Rental By Customer Name Selected");break;}
                case 14:{ System.out.println("Search Rental By Car ID Selected");break;}
                case 15:{ System.out.println("Save Data Selected");break;}
                default:System.out.println("Invalid Choice");break;
            }
            
        }
        
   
    }
}