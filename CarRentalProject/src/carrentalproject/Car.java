package carrentalproject;

public abstract class Car {
    
    private String carID;
    private String model;
    private boolean available;
    
        public Car(String carID, String model)
        {
            this.carID = carID;
            this.model = model;
            this.available = true;
        }
        public void setCarID(String carID){this.carID = carID;}
        public void setModel(String model){this.model = model;}
        public void setAvailable(boolean available){this.available = available;}
        
        public String getCarID(){return carID;}
        public String getModel(){return model;}
        public boolean getAvailable(){return available;}
        
        public abstract double RentalCost();
                
    
    
}
