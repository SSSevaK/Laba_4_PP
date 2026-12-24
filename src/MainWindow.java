
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.text.SimpleDateFormat;
import java.util.Date;

public class MainWindow extends JFrame
{
    add_remove_vehicle storage = new add_remove_vehicle();
    DefaultTableModel model = new DefaultTableModel(new String[]{"ID", "Модель", "Тип", "Категория", "Мощность", "Цена", "Дата", "Скорость"}, 0);
    JTable table = new JTable(model);
    public MainWindow()
    {
        setTitle("Учёт транспорта");
        setSize(900, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        try
        {
            file.getInstance().read("input.txt", storage);
        }
        catch (Exception e)
        {
            JOptionPane.showMessageDialog(this, "Не удалось загрузить input.txt");
        }
        JPanel buttons = new JPanel();
        JButton addButton = new JButton("Добавить");
        JButton remove = new JButton("Удалить");
        JButton price = new JButton("По цене");
        JButton modelSort = new JButton("По модели");
        JButton jsonSave = new JButton("Сохранить JSON");
        JButton jsonRead = new JButton("Загрузить JSON");
        JButton xmlSave = new JButton("Сохранить XML");
        JButton xmlRead = new JButton("Загрузить XML");
        buttons.add(addButton);
        buttons.add(remove);
        buttons.add(price);
        buttons.add(modelSort);
        buttons.add(jsonSave);
        buttons.add(jsonRead);
        buttons.add(xmlSave);
        buttons.add(xmlRead);
        getContentPane().setLayout(new BorderLayout());
        getContentPane().add(new JScrollPane(table), BorderLayout.CENTER);
        getContentPane().add(buttons, BorderLayout.SOUTH);
        addButton.addActionListener(e -> addVehicle());
        remove.addActionListener(e -> removeVehicle());
        price.addActionListener(e ->
        {
            storage.Sort_price();
            updateTable();
        });
        modelSort.addActionListener(e ->
        {
            storage.Sort_model();
            updateTable();
        });
        jsonSave.addActionListener(e ->
        {
            new Thread(() ->
            {
                jsonFile.writeJson("vehicles.json", storage);
                SwingUtilities.invokeLater(() -> JOptionPane.showMessageDialog(this, "JSON сохранён"));
            }).start();
        });
        jsonRead.addActionListener(e ->
        {
            new Thread(() ->
            {
                try
                {
                    jsonFile.readJson("vehicles.json", storage);
                    SwingUtilities.invokeLater(() ->
                    {
                        updateTable();
                        JOptionPane.showMessageDialog(this, "JSON загружен");
                    });
                }
                catch (Exception ex)
                {
                    SwingUtilities.invokeLater(() ->
                            JOptionPane.showMessageDialog(this, "Ошибка чтения JSON"));
                }
            }).start();
        });
        xmlSave.addActionListener(e ->
        {
            new Thread(() ->
            {
                xmlFile.writeXml("vehicles.xml", storage);
                SwingUtilities.invokeLater(() -> JOptionPane.showMessageDialog(this, "XML сохранён"));
            }).start();
        });
        xmlRead.addActionListener(e ->
        {
            new Thread(() ->
            {
                try
                {
                    xmlFile.readXml("vehicles.xml", storage);
                    SwingUtilities.invokeLater(() ->
                    {
                        updateTable();
                        JOptionPane.showMessageDialog(this, "XML загружен");
                    });
                }
                catch (Exception ex)
                {
                    SwingUtilities.invokeLater(() ->
                            JOptionPane.showMessageDialog(this, "Ошибка чтения XML"));
                }
            }).start();
        });
        updateTable();
        setVisible(true);
    }
    void updateTable()
    {
        model.setRowCount(0);
        for (Vehicle v : storage.getMy_list())
        {
            model.addRow(new Object[]{
                    v.get_id(),
                    v.get_model(),
                    v.getClass().getSimpleName(),
                    v.get_type(),
                    v.get_power(),
                    v.get_price(),
                    v.get_date(),
                    v.get_speed()
            });
        }
    }
    void addVehicle()
    {
        String[] types = {"moto", "kvadr", "moped", "skuter"};

        JComboBox<String> type = new JComboBox<>(types);
        JTextField id = new JTextField();
        JTextField model = new JTextField();
        JTextField category = new JTextField();
        JTextField power = new JTextField();
        JTextField price = new JTextField();
        JTextField date = new JTextField();
        JTextField speed = new JTextField();
        JTextField extra1 = new JTextField();
        JTextField extra2 = new JTextField();
        JPanel panel = new JPanel(new GridLayout(10, 2));
        panel.add(new JLabel("Вид транспорта"));
        panel.add(type);
        panel.add(new JLabel("ID"));
        panel.add(id);
        panel.add(new JLabel("Модель"));
        panel.add(model);
        panel.add(new JLabel("Категория"));
        panel.add(category);
        panel.add(new JLabel("Мощность"));
        panel.add(power);
        panel.add(new JLabel("Цена"));
        panel.add(price);
        panel.add(new JLabel("Дата (MM.yyyy)"));
        panel.add(date);
        panel.add(new JLabel("Скорость"));
        panel.add(speed);
        panel.add(new JLabel("Дополнительное поле 1"));
        panel.add(extra1);
        panel.add(new JLabel("Дополнительное поле 2"));
        panel.add(extra2);
        int answer = JOptionPane.showConfirmDialog(this, panel, "Новый транспорт", JOptionPane.OK_CANCEL_OPTION);
        if (answer != JOptionPane.OK_OPTION)
        {
            return;
        }
        try
        {
            SimpleDateFormat format = new SimpleDateFormat("MM.yyyy");
            Date d = format.parse(date.getText());
            double p = Double.parseDouble(power.getText());
            double pr = Double.parseDouble(price.getText());
            double s = Double.parseDouble(speed.getText());
            if (storage.getMy_Map().containsKey(id.getText()))
            {
                JOptionPane.showMessageDialog(this, "Такой ID уже существует");
                return;
            }
            VehicleDirector director = new VehicleDirector();
            Vehicle v;
            switch ((String) type.getSelectedItem())
            {
                case "moto":
                    v = director.constructMoto(new MotoBuilder(),
                            id.getText(), model.getText(), category.getText(),
                            p, pr, d, s,
                            Integer.parseInt(extra1.getText()),
                            Boolean.parseBoolean(extra2.getText()));
                    break;

                case "kvadr":
                    v = director.constructKvadr(new KvadrBuilder(),
                            id.getText(), model.getText(), category.getText(),
                            p, pr, d, s,
                            Double.parseDouble(extra1.getText()),
                            Integer.parseInt(extra2.getText()));
                    break;

                case "moped":
                    v = director.constructMoped(new ModepBuilder(),
                            id.getText(), model.getText(), category.getText(),
                            p, pr, d, s,
                            Double.parseDouble(extra1.getText()),
                            Integer.parseInt(extra2.getText()));
                    break;

                default:
                    v = director.constructSkuter(new ScuterBuilder(),
                            id.getText(), model.getText(), category.getText(),
                            p, pr, d, s,
                            Integer.parseInt(extra1.getText()),
                            Integer.parseInt(extra2.getText()));
                    break;
            }
            storage.add(v);
            updateTable();
        }
        catch (Exception e)
        {
            JOptionPane.showMessageDialog(this, "Проверьте введённые данные");
        }
    }
    void removeVehicle()
    {
        int selected = table.getSelectedRow();

        if (selected == -1)
        {
            JOptionPane.showMessageDialog(this, "Выберите транспорт");
            return;
        }
        String id = model.getValueAt(selected, 0).toString();
        Vehicle v = storage.getMy_Map().get(id);
        storage.getMy_list().remove(v);
        storage.getMy_Map().remove(id);
        updateTable();
    }
}
