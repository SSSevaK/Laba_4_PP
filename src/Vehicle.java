import java.text.SimpleDateFormat;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;

@JsonTypeInfo(use = JsonTypeInfo.Id.NAME, include = JsonTypeInfo.As.PROPERTY, property = "vehicleClass")
@JsonSubTypes({
    @JsonSubTypes.Type(value = moto.class, name = "moto"),
    @JsonSubTypes.Type(value = kvadr.class, name = "kvadr"),
    @JsonSubTypes.Type(value = moped.class, name = "moped"),
    @JsonSubTypes.Type(value = skuter.class, name = "skuter")
})
public abstract class Vehicle
{
    private String id;
    private String model;
    private String type;
    private String vehicleClass;
    private double  power;
    private double  price;
    private Date  date;
    private double  speed;

    public Vehicle()
    {
    }
    public Vehicle(String id_1, String model_1, String type_1, double  power_1, double  price_1, Date  date_1, double speed_1)
    {
        this.id = id_1;
        this.model = model_1;
        this.date = date_1;
        this.speed = speed_1;
        this.type = type_1;
        this.price = price_1;
        this.power = power_1;
        this.vehicleClass = this.getClass().getSimpleName().toLowerCase();
    }
    public String get_id()
    {
        return id;
    }
    public String get_model()
    {
        return model;
    }
    public String get_type()
    {
        return type;
    }
    public String getVehicleClass()
    {
        return vehicleClass;
    }
    public void setVehicleClass(String vehicleClass)
    {
        this.vehicleClass = vehicleClass;
    }
    public Double get_power()
    {
        return power;
    }
    public Double get_price()
    {
        return price;
    }
    public Date get_date()
    {
        return date;
    }
    public Double get_speed()
    {
        return speed;
    }
    public void set_id(String new_id)
    {
        id = new_id;
    }
    public void set_model(String new_model)
    {
       model = new_model;
    }
    public void set_type(String new_type)
    {
      type = new_type;
    }
    public void set_power(Double new_power)
    {
       power = new_power;
    }
    public void set_price(Double new_price)
    {
       price = new_price;
    }
    public void set_date(Date new_date)
    {
      date = new_date;
    }
    public void set_speed(Double new_speed)
    {
      speed = new_speed;
    }
    static SimpleDateFormat format = new SimpleDateFormat("MM.yyyy");
    @Override
    public String toString()
    {
        return "id: " + id + " model: " + model + " type: " + type + " power: " + power + " price: " + price + " data: " + format.format(date) + " speed: " + speed;
    }
}