import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.core.type.TypeReference;
import java.io.*;
import java.util.*;

public class jsonFile
{
    public static void writeJson(String fileName, add_remove_vehicle storage)
    {
        ObjectMapper mapper = new ObjectMapper();
        try
        {
            mapper.writerWithDefaultPrettyPrinter().writeValue(new File(fileName), storage.getMy_list());
        }
        catch (IOException e)
        {
            System.out.println("Ошибка записи JSON: " + e.getMessage());
        }
    }

    public static void printJson(String fileName)
    {
        ObjectMapper mapper = new ObjectMapper();
        try
        {
            List<Vehicle> list = mapper.readValue(new File(fileName), new TypeReference<List<Vehicle>>() {});
            System.out.println(mapper.writerWithDefaultPrettyPrinter().writeValueAsString(list));
        }
        catch (IOException e)
        {
            System.out.println("Ошибка вывода JSON: " + e.getMessage());
        }
    }
    public static void readJson(String fileName, add_remove_vehicle storage) throws IOException
    {
        ObjectMapper mapper = new ObjectMapper();

        List<Vehicle> list = mapper.readValue(
                new File(fileName),
                new TypeReference<List<Vehicle>>() {}
        );

        for (Vehicle v : list)
            storage.add(v);
    }
}
