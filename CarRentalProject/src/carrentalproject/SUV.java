package carrentalproject;

public class SUV extends Car{
    private boolean is4WD;
    
    public SUV(String carID, String model, boolean is4WD)
    {
        super(carID , model);
        setIs4WD(is4WD);
    }
    
    public final void setIs4WD(boolean is4WD){this.is4WD = is4WD;}
    public boolean is4WD(){return is4WD;}
    
    @Override
    public double rentalCost()
    {
        return 134.5;
    }
}
