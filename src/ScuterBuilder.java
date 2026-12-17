import java.util.Date;
public class ScuterBuilder implements VehicleBuilder
{
    private skuter vehicle;
    @Override
    public void reset()
    {
        vehicle = new skuter();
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
    public void setHeadlights(int headlights)
    {
        vehicle.set_headlights(headlights);
    }
    @Override
    public Vehicle getResult()
    {
        return vehicle;
    }
}
