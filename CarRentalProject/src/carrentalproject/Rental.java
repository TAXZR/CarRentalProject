package carrentalproject;


public class Rental {

    //المتغيرات
    private int rentalID;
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
        this.rentalID = totalRentals;
    }

    //السيت و القيت
    public int getRentalID() {
        return rentalID;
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
        return "Rental ID: " + rentalID
                + ", Customer: " + customer.getCustomerName()
                + ", Car: " + car.getCarID()
                + ", Days: " + days
                + ", Cost: " + calculateCost();
    }

    //للحفظ في الملف
    public String toFileString() {
        return rentalID + "," + car.getCarID() + "," + customer.getCustomerID() + "," + days;
    }

    //دالة الستاتك
    public static int getTotalRentals() {
        return totalRentals;  
    }

}