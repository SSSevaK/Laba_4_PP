import java.util.Date;

public class VehicleDirector
{
    public Vehicle constructMoto(MotoBuilder builder, String id, String model, String type, double power, double price, Date date, double speed, int cilindr, boolean seat)
    {
        builder.reset();
        builder.setId(id);
        builder.setModel(model);
        builder.setType(type);
        builder.setPower(power);
        builder.setPrice(price);
        builder.setDate(date);
        builder.setSpeed(speed);
        builder.setCilindr(cilindr);
        builder.setPacangerSeet(seat);
        return builder.getResult();
    }

    public Vehicle constructKvadr(KvadrBuilder builder, String id, String model, String type, double power, double price, Date date, double speed, double fuel, int headlights)
    {
        builder.reset();
        builder.setId(id);
        builder.setModel(model);
        builder.setType(type);
        builder.setPower(power);
        builder.setPrice(price);
        builder.setDate(date);
        builder.setSpeed(speed);
        builder.setFuel(fuel);
        builder.setHeadlights(headlights);
        return builder.getResult();
    }

    public Vehicle constructMoped(ModepBuilder builder, String id, String model, String type, double power, double price, Date date, double speed, double fuel, int seat)
    {
        builder.reset();
        builder.setId(id);
        builder.setModel(model);
        builder.setType(type);
        builder.setPower(power);
        builder.setPrice(price);
        builder.setDate(date);
        builder.setSpeed(speed);
        builder.setFuel(fuel);
        builder.setPacangerSeet(seat);
        return builder.getResult();
    }

    public Vehicle constructSkuter(ScuterBuilder builder, String id, String model, String type, double power, double price, Date date, double speed, int cilindr, int headlights)
    {
        builder.reset();
        builder.setId(id);
        builder.setModel(model);
        builder.setType(type);
        builder.setPower(power);
        builder.setPrice(price);
        builder.setDate(date);
        builder.setSpeed(speed);
        builder.setCilindr(cilindr);
        builder.setHeadlights(headlights);
        return builder.getResult();
    }
}
