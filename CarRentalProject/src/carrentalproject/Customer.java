package carrentalproject;

 public class Customer {
    private String customerID;
    private String customerName;
    private int age;
    private String phoneNumber;

    public Customer(String customerID, String customerName, int age, String phoneNumber) {
        setCustomerID(customerID);
        setCustomerName(customerName);
        setAge(age);
        setPhoneNumber(phoneNumber);
    }

    public String getCustomerID() {
        return customerID;
    }

    public void setCustomerID(String customerID) {
        if (customerID == null || !customerID.matches("\\d+"))
            {
                throw new IllegalArgumentException("Invalid , Just Type Numbers.");
            }
            this.customerID = customerID;
            
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        if (customerName == null || customerName.trim().isEmpty() || !customerName.matches("[A-Za-z ]+")) {
            throw new IllegalArgumentException("Invalid Name");
        } else {
            this.customerName = customerName;
        }
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        if (age >= 18) {
            this.age = age;
        } else {
            throw new IllegalArgumentException("Age must be 18 or more");
        }
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        if (phoneNumber == null || !phoneNumber.matches("05\\d{8}")) {
            throw new IllegalArgumentException("Invalid Phone Number");
        } else {
            this.phoneNumber = phoneNumber;
        }
    }

    @Override
    public String toString() {
        return ("ID: " + customerID + ", Name: " + customerName + ", Age: " + age + ", Phone: " + phoneNumber);
    }
}