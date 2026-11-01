package carrentalproject;

public abstract class Car implements Rentable{
    
    private String carID;
    private String model;
    private boolean available;
    
        public Car(String carID, String model)
        {
            setCarID(carID);
            setModel(model);
            this.available = true;
        }
        public final void setCarID(String carID)
        {
            if (carID == null || !carID.matches("\\d+"))
            {
                throw new IllegalArgumentException("Invalid , Just Type Numbers.");
            }
            this.carID = carID;
            
        }
        
        
        public final void setModel(String model)
        {
            if (model == null || model.trim().isEmpty())
            {
                throw new IllegalArgumentException("Invalid Model: Cannot Be Empty.");
            }
            this.model = model;
        }
        
        public String getCarID(){return carID;}
        public String getModel(){return model;}
        
        @Override
        public boolean isAvailable(){return available;}
        
        @Override
        public void rent()
        {
            if (available == true) 
            {
            this.available = false;
            }
            else
            {
                throw new IllegalStateException("This Car Is Already Rented");
            }
        }
        
        @Override
        public void returnCar()
        {
            if (available == false) 
            {
            this.available = true;
            }
            else
            {
                throw new IllegalStateException("This Car Is Not Rented");
            }
        }
        
        
        public abstract double rentalCost();
                
    
    
}