import java.util.*;

public class add_remove_vehicle
{
    private List<Vehicle> my_list = new ArrayList<>();
    private Map<String, Vehicle> my_map = new HashMap<>();
    public void add(Vehicle my_vehicle)
    {
        my_list.add(my_vehicle);
        my_map.put(my_vehicle.get_id(), my_vehicle);
    }
    public void remove(String name, String id)
    {
        my_list.remove(name);
        my_map.remove(id);
    }
    public List<Vehicle> getMy_list()
    {
        return my_list;
    }
    public Map<String, Vehicle> getMy_Map()
    {
        return my_map;
    }
    public void Sort_model()
    {
        my_list.sort(Comparator.comparing(Vehicle::get_model));

    }
    public void Sort_price()
    {
        my_list.sort(Comparator.comparing(Vehicle::get_price));
    }
}