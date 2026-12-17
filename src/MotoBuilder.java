import java.util.Date;
public class MotoBuilder implements VehicleBuilder
{
    private moto vehicle;
    @Override
    public void reset()
    {
        vehicle = new moto();
    }
    @Override
    public void setId(String id)
    {
        vehicle.set_id(id);
    }
    @Override
    public void setModel(String model)
    {
        vehicle.set_model(model);
    }
    @Override
    public void setType(String type)
    {
        vehicle.set_type(type);
    }
    @Override
    public void setPower(double power)
    {
        vehicle.set_power(power);
    }
    @Override
    public void setPrice(double price)
    {
        vehicle.set_price(price);
    }
    @Override
    public void setDate(Date date)
    {
        vehicle.set_date(date);
    }
    @Override
    public void setSpeed(double speed)
    {
        vehicle.set_speed(speed);
    }
    public void setCilindr(int cilindr)
    {
        vehicle.set_cilindr(cilindr);
    }
    public void setPacangerSeet(boolean pacanger_seet)
    {
        vehicle.set_pacanger_seet(pacanger_seet);
    }
    @Override
    public Vehicle getResult()
    {
        return vehicle;
    }
}
