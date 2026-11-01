package carrentalproject;

public class LuxuryCar extends Car{
    private int horsepower;
    
    public LuxuryCar(String carID, String model, int horsepower)
    {
        super(carID , model);
        setHorsePower(horsepower);
    }
    
    public void setHorsePower(int horsepower)
    {
        if (horsepower <= 0) {
            throw new IllegalArgumentException("Invalid Horse Power Number.");
        }
        this.horsepower = horsepower;
    }
    public int getHorsePower(){return horsepower;}
    
    @Override
    public double rentalCost()
    {
        return 289.5;
    }
}
