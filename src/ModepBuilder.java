import java.util.Date;
public class ModepBuilder implements VehicleBuilder
{
    private moped vehicle;
    @Override
    public void reset()
    {
        vehicle = new moped();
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
    public void setFuel(double fuel)
    {
        vehicle.set_fuel(fuel);
    }
    public void setPacangerSeet(int pacanger_seet)
    {
        vehicle.set_pacanger_seet(pacanger_seet);
    }
    @Override
    public Vehicle getResult()
    {
        return vehicle;
    }
}
