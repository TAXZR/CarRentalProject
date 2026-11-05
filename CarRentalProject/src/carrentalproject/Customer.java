package carrentalproject;

 public class Customer {
    private String customerId;
    private String name;
    private int age;
    private String phoneNumber;

    public Customer(String customerId, String name, int age, String phoneNumber) {
        setCustomerId(customerId);
        setName(name);
        setAge(age);
        setPhoneNumber(phoneNumber);
    }

    public String getCustomerId() {
        return customerId;
    }

    public void setCustomerId(String customerId) {
        this.customerId = customerId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name.matches("[A-Za-z ]+")) {
            this.name = name;
        } else {
            throw new IllegalArgumentException("Invalid name");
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
        if (phoneNumber.matches("05\\d{8}")) {
            this.phoneNumber = phoneNumber;
        } else {
            throw new IllegalArgumentException("Invalid phone number");
        }
    }

    public String toString() {
        return "ID: " + customerId + ", Name: " + name + ", Age: " + age + ", Phone: " + phoneNumber;
    }
}