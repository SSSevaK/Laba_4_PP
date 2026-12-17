import java.util.Date;
public class kvadr extends Vehicle
{
    private double fuel;
    private int headlights;


    public kvadr()
    {
    }
    public kvadr(String id_1, String model_1, String type_1, double  power_1, double  price_1, Date  date_1, double speed_1, double fuel_1, int headlights_1)
    {
        super(id_1,model_1,type_1,power_1,price_1,date_1,speed_1);
        this.fuel = fuel_1;
        this.headlights = headlights_1;
    }

    public double get_fuel()
    {
        return fuel;
    }
    public int get_headlights()
    {
        return headlights;
    }
    public void set_fuel(double fuel_1)
    {
        fuel = fuel_1;
    }
    public void set_headlights(int headlights_1)
    {
        headlights = headlights_1;
    }
    @Override
    public String toString()
    {
        return "basic information ( " + super.toString() + " ) " + "fuel: " + fuel + " headlights: " + headlights;
    }
}