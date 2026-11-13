/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package carrentalproject;

/**
 *
 * @author Talal Al-Shehri
 */
public class Agency {
    //المتغيرات
    private static final String name = "TU CarRintal";
    private Car[] cars;
    private Customer[]customers;
    private Rental[]rental;
    private int carCount;
    private int customerCount;
    private int rentalCount;
    private static int totalRentals;
    
    //الكونستركتر
    public Agency (int capacity){
       if (capacity<=0){
           throw new IllegalArgumentException("capacity must be greater than 0");
       }
       cars = new Car [capacity];
       customers = new Customer [capacity];
       rental = new Rental [capacity];
    }
    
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
    public boolean addCustomer(Customer customer) {
    if (customer == null) {
        return false;
    }

    if (searchCustomerByID(customer.getId()) != null) {
        return false;
    }

    if (customerCount == customers.length) {
        return false;
    }

    customers[customerCount] = customer;
    customerCount++;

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
    
}
