package carrentalproject;

public class EconomyCar extends Car{
    private double fuelEfficiency;
    
    public EconomyCar(String carID, String model, double fuelEfficiency)
    {
        super(carID , model);
        setFuelEfficiency(fuelEfficiency);
    }
    
    public final void setFuelEfficiency(double fuelEfficiency)
    {
        if (fuelEfficiency <= 0)
        {
            throw new IllegalArgumentException("Illegal Efficiency Value.");
        }
        this.fuelEfficiency = fuelEfficiency;
    }
    public double getFuelEfficiency(){return fuelEfficiency;}
    
    @Override
    public double rentalCost()
    {
        return 87.5;
    }
}
