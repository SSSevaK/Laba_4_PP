import java.util.Date;
public class skuter extends Vehicle
{
    private int cilindr;
    private int headlights;


    public skuter()
    {
    }
    public skuter(String id_1, String model_1, String type_1, double  power_1, double  price_1, Date  date_1, double speed_1, int cilindr_1, int headlights_1)
    {
        super(id_1,model_1,type_1,power_1,price_1,date_1,speed_1);
        this.cilindr = cilindr_1;
        this.headlights = headlights_1;
    }

    public int get_cilindr()
    {
        return cilindr;
    }
    public int get_headlights()
    {
        return headlights;
    }
    public void set_cilindr(int cilindr_1)
    {
        cilindr = cilindr_1;
    }
    public void set_headlights(int headlights_1)
    {
        headlights = headlights_1;
    }
    @Override
    public String toString()
    {
        return "basic information ( " + super.toString() + " ) " + "cilindr: " + cilindr + " headlights: " + headlights;
    }
}