/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package carrentalproject;

/**
 *
 * @author Talal Al-Shehri
 */
كذا ؟
public class Rental {

    //المتغيرات
    private Car car;
    private Customer customer;
    private int days;
    private static int totalRentals = 0;

    //الدوال:

    //الكونستركتر
    public Rental(Car car, Customer customer, int days) {
        if (car == null || customer == null || days <= 0) {
            throw new IllegalArgumentException("Invalid rental information");
        }

        this.car = car;
        this.customer = customer;
        this.days = days;
        totalRentals++;
    }

    //السيت و القيت
    public int getDays() {
        return days;
    }

    public void setDays(int days) {
        if (days > 0) {
            this.days = days;
        }
    }

    public Car getCar() {
        return car;
    }

    public Customer getCustomer() {
        return customer;
    }

    //حساب تكلفه التأجير
    public double calculateCost() {
    double total = days * car.rentalCost(); 
    if (days >= 7) {
        total *= 0.9;
    }
    return total;

    }

    //دالة الستاتك
    public static int getTotalRentals() {
        return totalRentals;
    }

}
