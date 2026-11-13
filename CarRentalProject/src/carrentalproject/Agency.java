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
    for (Car car : cars) {
        if (car.getCarID().equals(id)){
        return car;
        }
   }
      return null;
  }
    
   // البحث عن العميل 
    public Customer searchCustomerByID (String id){
    for (Customer customers : customers) {
        if (customers.getCustomerID().equals(id)){
        return customers;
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

    if (searchCustomerByID(customer.getCustomerID()) != null) {
        return false;
    }

    if (customerCount == customers.length) {
        return false;
    }

    customers[customerCount] = customer;
    customerCount++;

    return true;
}
    
}
