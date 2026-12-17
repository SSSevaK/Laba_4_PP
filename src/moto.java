import java.util.Date;
public class moto extends Vehicle
{
  private int cilindr;
  private boolean pacanger_seet;


  public moto()
  {
  }
  public moto(String id_1, String model_1, String type_1, double  power_1, double  price_1, Date  date_1, double speed_1, int cilindr_1, boolean pacanger_seet_1)
  {
        super(id_1,model_1,type_1,power_1,price_1,date_1,speed_1);
        this.cilindr = cilindr_1;
        this.pacanger_seet = pacanger_seet_1;
  }

    public int get_cilindr()
    {
        return cilindr;
    }
    public boolean get_pacanger_seet()
    {
        return pacanger_seet;
    }
    public void set_cilindr(int cilindr_1)
    {
        cilindr = cilindr_1;
    }
    public void set_pacanger_seet(boolean pacanger_seet_1)
    {
        pacanger_seet = pacanger_seet_1;
    }
    @Override
    public String toString()
    {
        return "basic information ( " + super.toString() + " ) " + "cilindr: " + cilindr + " pacanger_seet: " + pacanger_seet;
    }
}