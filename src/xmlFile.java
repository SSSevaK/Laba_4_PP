import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import javax.xml.transform.OutputKeys;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import java.io.*;
import java.util.*;
import java.text.SimpleDateFormat;
import java.util.Date;

public class xmlFile
{
    private static final SimpleDateFormat FMT = new SimpleDateFormat("MM.MM.yyyy");
    public static void writeXml(String fileName, add_remove_vehicle storage)
    {
        try
        {
            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            DocumentBuilder builder = factory.newDocumentBuilder();
            Document doc = builder.newDocument();
            Element root = doc.createElement("vehicles");
            doc.appendChild(root);
            for (Vehicle v : storage.getMy_list())
            {
                Element vehicleEl = doc.createElement("vehicle");
                vehicleEl.setAttribute("type", v.getClass().getSimpleName().toLowerCase());
                writeTag(doc, vehicleEl, "id", v.get_id());
                writeTag(doc, vehicleEl, "model", v.get_model());
                writeTag(doc, vehicleEl, "vehicleType", v.get_type());
                writeTag(doc, vehicleEl, "power", String.valueOf(v.get_power()));
                writeTag(doc, vehicleEl, "price", String.valueOf(v.get_price()));
                writeTag(doc, vehicleEl, "date", FMT.format(v.get_date()));
                writeTag(doc, vehicleEl, "speed", String.valueOf(v.get_speed()));
                if (v instanceof moto)
                {
                    moto m = (moto) v;
                    writeTag(doc, vehicleEl, "cilindr", String.valueOf(m.get_cilindr()));
                    writeTag(doc, vehicleEl, "pacanger_seet", String.valueOf(m.get_pacanger_seet()));
                }
                else if (v instanceof kvadr)
                {
                    kvadr k = (kvadr) v;
                    writeTag(doc, vehicleEl, "fuel", String.valueOf(k.get_fuel()));
                    writeTag(doc, vehicleEl, "headlights", String.valueOf(k.get_headlights()));
                }
                else if (v instanceof moped)
                {
                    moped m = (moped) v;
                    writeTag(doc, vehicleEl, "fuel", String.valueOf(m.get_fuel()));
                    writeTag(doc, vehicleEl, "pacanger_seet", String.valueOf(m.get_pacanger_seet()));
                }
                else if (v instanceof skuter)
                {
                    skuter s = (skuter) v;
                    writeTag(doc, vehicleEl, "cilindr", String.valueOf(s.get_cilindr()));
                    writeTag(doc, vehicleEl, "headlights", String.valueOf(s.get_headlights()));
                }

                root.appendChild(vehicleEl);
            }
            TransformerFactory tf = TransformerFactory.newInstance();
            Transformer t = tf.newTransformer();
            t.setOutputProperty(OutputKeys.INDENT, "yes");
            t.setOutputProperty(OutputKeys.ENCODING, "UTF-8");
            t.setOutputProperty("{http://xml.apache.org/xslt}indent-amount", "2");
            t.transform(new DOMSource(doc), new StreamResult(new File(fileName)));
        }
        catch (Exception e)
        {
            System.out.println("Ошибка записи XML: " + e.getMessage());
        }
    }

    private static void writeTag(Document doc, Element parent, String name, String value)
    {
        Element el = doc.createElement(name);
        el.setTextContent(value);
        parent.appendChild(el);
    }
    public static void printXml(String fileName)
    {
        try (BufferedReader reader = new BufferedReader(new FileReader(fileName)))
        {
            String line;
            while ((line = reader.readLine()) != null)
            {
                System.out.println(line);
            }
        }
        catch (IOException e)
        {
            System.out.println("Ошибка вывода XML: " + e.getMessage());
        }
    }

    public static void readXml(String fileName, add_remove_vehicle storage) throws Exception
    {
        DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
        Document doc = factory.newDocumentBuilder().parse(new File(fileName));
        doc.getDocumentElement().normalize();
        NodeList list = doc.getElementsByTagName("vehicle");
        for (int i = 0; i < list.getLength(); i++)
        {
            Node node = list.item(i);
            if (node.getNodeType() != Node.ELEMENT_NODE) continue;
            Element el = (Element) node;
            String type = el.getAttribute("type");
            String id = getText(el, "id");
            String model = getText(el, "model");
            String vtype = getText(el, "vehicleType");
            double power = Double.parseDouble(getText(el, "power"));
            double price = Double.parseDouble(getText(el, "price"));
            Date date = FMT.parse(getText(el, "date"));
            double speed = Double.parseDouble(getText(el, "speed"));
            Vehicle vehicle = buildVehicle(type, id, model, vtype, power, price, date, speed, el);
            if (vehicle != null) storage.add(vehicle);
        }
    }
    private static String getText(Element el, String tag)
    {
        NodeList nl = el.getElementsByTagName(tag);
        return nl.getLength() > 0 ? nl.item(0).getTextContent() : "";
    }
    private static Vehicle buildVehicle(String type, String id, String model, String vtype, double power, double price, Date date, double speed, Element el)
    {
        try
        {
            switch (type.toLowerCase())
            {
                case "moto":
                    return new moto(id, model, vtype, power, price, date, speed,
                            Integer.parseInt(getText(el, "cilindr")),
                            Boolean.parseBoolean(getText(el, "pacanger_seet")));
                case "kvadr":
                    return new kvadr(id, model, vtype, power, price, date, speed,
                            Double.parseDouble(getText(el, "fuel")),
                            Integer.parseInt(getText(el, "headlights")));
                case "moped":
                    return new moped(id, model, vtype, power, price, date, speed,
                            Double.parseDouble(getText(el, "fuel")),
                            Integer.parseInt(getText(el, "pacanger_seet")));
                case "skuter":
                    return new skuter(id, model, vtype, power, price, date, speed,
                            Integer.parseInt(getText(el, "cilindr")),
                            Integer.parseInt(getText(el, "headlights")));
                default:
                    System.out.println("Неизвестный тип транспорта: " + type);
                    return null;
            }
        }
        catch (Exception e)
        {
            System.out.println("Ошибка парсинга транспорта " + id + ": " + e.getMessage());
            return null;
        }
    }
}
