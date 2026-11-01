/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package carrentalproject;

/**
 *
 * @author Talal Al-Shehri
 */
public class Rental {
    
    //المتغيرات
    private Car car;
    private Customer customer;
    private int days;
    private double price;
    private static int totalRentals = 0;
    
    // الدوال:
    
    
    //الديفولت كونستركتر
    public Rental (){
    this.days=1;
    this.price=100;
    this.car="SUV";
    this.customer="NoOne";
    totalRentals++;
    }
    
    //السيت كونستركتر
    public Rental(Car car,Customer customer,int days,double price){
    this.car=car;
    this.customer=customer;
    this.days=days;
    this.price=price;
    totalRentals++;
    }
    
    // القيت
    public void getDays(int days){
    this.days=days;
    }
    
    public void getPrice(double price){
    this.price=price;
    
    public void getCar(Car car){
    this.car=car;
    }
    
    public void getCustomer(Customer customer){
    this.customer=customer;
    }
    
    public double cost (int days,double rentalCost){
        return days*rentalCost;
    }
    
    public static int getTotalRentals() {
    return totalRentals;
}
    
    
  
}
