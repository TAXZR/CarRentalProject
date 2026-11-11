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
    private int rentalId;
    private Car car;
    private Customer customer;
    private int days;
    private static int totalRentals = 0;
    private static final double DISCOUNT = 0.9;

    //الدوال:

    //الكونستركتر
    public Rental(Car car, Customer customer, int days) {
        if (car == null || customer == null || days <= 0) {
            throw new IllegalArgumentException("Invalid rental information");
        }

        if (!car.isAvailable()) {
            throw new IllegalStateException("Car is not available");
        }

        this.car = car;
        this.customer = customer;
        this.days = days;
        car.rent();
        totalRentals++;
        this.rentalId = totalRentals;
    }

    //السيت و القيت
    public int getRentalId() {
        return rentalId;
    }

    public int getDays() {
        return days;
    }

    public void setDays(int days) {
        if (days <= 0) {
            throw new IllegalArgumentException("Days must be greater than 0");
        }
        this.days = days;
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
            total *= DISCOUNT;
        }

        return total;
    }

    //للعرض
    @Override
    public String toString() {
        return "Rental ID: " + rentalId
                + ", Customer: " + customer.getName()
                + ", Car: " + car.getId()
                + ", Days: " + days
                + ", Cost: " + calculateCost();
    }

    //للحفظ في الملف
    public String toFileString() {
        return rentalId + "," + car.getId() + "," + customer.getId() + "," + days;
    }

    //دالة الستاتك
    public static int getTotalRentals() {
        return totalRentals;
    }

}