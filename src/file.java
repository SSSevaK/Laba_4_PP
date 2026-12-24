import java.io.*;
import java.text.SimpleDateFormat;
import java.util.Date;

public class file
{
    private static file instance;

    private file()
    {
    }
    public static file getInstance()
    {
        if (instance == null)
        {
            instance = new file();
        }
        return instance;
    }
    public void read(String file_name, add_remove_vehicle storage) throws IOException
    {
        SimpleDateFormat format = new SimpleDateFormat("MM.yyyy");
        format.setLenient(false);
        try (BufferedReader reader = new BufferedReader(new FileReader(file_name)))
        {
            String temp_str;
            int lineNumber = 0;
            while ((temp_str = reader.readLine()) != null)
            {
                lineNumber++;
                try
                {
                    String[] parts = temp_str.split("\\s+");
                    if (parts.length != 10)
                    {
                        throw new IllegalArgumentException("Неверное количество полей");
                    }
                    String type = parts[0];
                    String id = parts[1];
                    String model = parts[2];
                    String vehicle_type = parts[3];
                    double power = Double.parseDouble(parts[4]);
                    double price = Double.parseDouble(parts[5]);
                    Date date;
                    try
                    {
                        date = format.parse(parts[6]);
                    }
                    catch (java.text.ParseException e)
                    {
                        throw new IllegalArgumentException("Неверная дата");
                    }
                    double speed = Double.parseDouble(parts[7]);
                    Vehicle vehicle = null;
                    if (power < 0 || price < 0 || speed < 0)
                    {
                        throw new IllegalArgumentException("Числа не могут быть отрицательными");
                    }
                    if (type.equals("moto"))
                    {
                        int cilindr = Integer.parseInt(parts[8]);
                        boolean pacanger_seet = Boolean.parseBoolean(parts[9]);
                        if(cilindr < 0)
                        {
                            throw new IllegalArgumentException(" цилиндров не может быть < 0");
                        }
                        vehicle = new moto(id, model, vehicle_type, power, price, date, speed, cilindr, pacanger_seet);
                    }
                    else if (type.equals("kvadr"))
                    {
                        double fuel = Double.parseDouble(parts[8]);
                        int headlights = Integer.parseInt(parts[9]);
                        if(fuel < 0 || headlights < 0)
                        {
                            throw new IllegalArgumentException("топлива и фар не может быть < 0");
                        }
                        vehicle = new kvadr(id, model, vehicle_type, power, price, date, speed, fuel, headlights);
                    }
                    else if (type.equals("moped"))
                    {
                        double fuel = Double.parseDouble(parts[8]);
                        int pacanger_seet = Integer.parseInt(parts[9]);
                        if(fuel < 0 || pacanger_seet < 0)
                        {
                            throw new IllegalArgumentException("топлива и пассажирских мест не может быть < 0");
                        }
                        vehicle = new moped(id, model, vehicle_type, power, price, date, speed, fuel, pacanger_seet);
                    }
                    else if (type.equals("skuter"))
                    {
                        int cilindr = Integer.parseInt(parts[8]);
                        int headlights = Integer.parseInt(parts[9]);
                        if(cilindr < 0 || headlights < 0)
                        {
                            throw new IllegalArgumentException("цилиндров и фар не может быть < 0");
                        }
                        vehicle = new skuter(id, model, vehicle_type, power, price, date, speed, cilindr, headlights);
                    }
                    if (vehicle != null)
                    {
                        storage.add(vehicle);
                    }
                    else
                    {
                        throw new IllegalArgumentException("Неизвестный тип транспорта: " + type);
                    }

                }
                catch (Exception e)
                {
                    System.out.println("Ошибка в строке " + lineNumber + ": " + e.getMessage());
                }
            }
        }
    }
    public void writeToFile(String filename, add_remove_vehicle storage)
    {
        try (PrintWriter writer = new PrintWriter(new FileWriter(filename)))
        {
            for (Vehicle vehicle : storage.getMy_list())
            {
                writer.println(vehicle.toString());
            }
        }
        catch (IOException e)
        {
            System.out.println("Ошибка записи файла: " + e.getMessage());
        }
    }
}