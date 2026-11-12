package carrentalproject;

 public class Customer {
    private String customerID;
    private String name;
    private int age;
    private String phoneNumber;

    public Customer(String customerId, String name, int age, String phoneNumber) {
        setCustomerID(customerId);
        setName(name);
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

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.trim().isEmpty() || !name.matches("[A-Za-z ]+")) {
            throw new IllegalArgumentException("Invalid Name");
        } else {
            this.name = name;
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
        return ("ID: " + customerID + ", Name: " + name + ", Age: " + age + ", Phone: " + phoneNumber);
    }
}