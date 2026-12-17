import java.util.Date;
public class moped extends Vehicle
{
    private double fuel;
    private int pacanger_seet;


    public moped()
    {
    }
    public moped(String id_1, String model_1, String type_1, double  power_1, double  price_1, Date  date_1, double speed_1, double fuel_1, int pacanger_seet_1)
    {
        super(id_1,model_1,type_1,power_1,price_1,date_1,speed_1);
        this.fuel = fuel_1;
        this.pacanger_seet = pacanger_seet_1;
    }

    public double get_fuel()
    {
        return fuel;
    }
    public int get_pacanger_seet()
    {
        return pacanger_seet;
    }
    public void set_fuel(double fuel_1)
    {
        fuel = fuel_1;
    }
    public void set_pacanger_seet(int pacanger_seet_1)
    {
        pacanger_seet = pacanger_seet_1;
    }
    @Override
    public String toString()
    {
        return "basic information ( " + super.toString() + " ) " + "fuel: " + fuel + " pacanger_seet: " + pacanger_seet;
    }
}