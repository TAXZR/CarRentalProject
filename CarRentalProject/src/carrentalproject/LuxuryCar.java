package carrentalproject;

public class LuxuryCar extends Car{
    private int horsepower;
    
    public LuxuryCar(String carID, String model, int horsepower)
    {
        super(carID , model);
        setHorsepower(horsepower);
    }
    
    public void setHorsepower(int horsepower)
    {
        if (horsepower <= 0) {
            throw new IllegalArgumentException("Invalid Horse Power Number.");
        }
        this.horsepower = horsepower;
    }
    public int getHorsepower(){return horsepower;}
    
    @Override
    public double rentalCost()
    {
        return 289.5;
    }
}
