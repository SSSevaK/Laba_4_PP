import java.util.Date;
public interface VehicleBuilder
{
    void reset();
    void setId(String id);
    void setModel(String model);
    void setType(String type);
    void setPower(double power);
    void setPrice(double price);
    void setDate(Date date);
    void setSpeed(double speed);
    Vehicle getResult();
}
