import java.util.Scanner;
import java.util.Date;
import java.text.SimpleDateFormat;
import javax.crypto.SecretKey;

    public class Menu
    {
        public static void run()
        {
            Scanner scan = new Scanner(System.in);
            add_remove_vehicle storage = new add_remove_vehicle();
            file fileManager = file.getInstance();
            try
            {
                fileManager.read("input.txt", storage);
            }
            catch (Exception e)
            {
                System.out.println("Ошибка чтения: " + e.getMessage());
            }

            while (true)
            {
                System.out.println("1 -- Удалить элемент");
                System.out.println("2 -- Добавить элемент");
                System.out.println("3 -- Сортировка по цене");
                System.out.println("4 -- Сортировка по модели");
                System.out.println("5 -- Вывести в файл");
                System.out.println("6 -- Редактировать строку в файле");
                System.out.println("12 -- XML (запись/чтение)");
                System.out.println("13 -- JSON (запись/чтение)");
                System.out.println("14 -- Шифрование (MD5/AES)");
                System.out.println("15 -- Архивация (ZIP)");
                System.out.println("16 -- Добавить элемент через Builder");
                System.out.print("Пункт: ");
                int choice = scan.nextInt();
                scan.nextLine();
                switch (choice)
                {
                    case 1:
                    {
                        System.out.print("Введите ID: ");
                        String id = scan.nextLine();
                        Vehicle vehicle = storage.getMy_Map().get(id);
                        if (vehicle != null)
                        {
                            storage.getMy_list().remove(vehicle);
                            storage.getMy_Map().remove(id);
                            System.out.println("Удалено");
                        }
                        else
                        {
                            System.out.println("Элемент не найден");
                        }
                        break;
                    }
                    case 2:
                    {
                        try
                        {
                            System.out.println("1 -- moto");
                            System.out.println("2 -- kvadr");
                            System.out.println("3 -- moped");
                            System.out.println("4 -- skuter");
                            int type = scan.nextInt();
                            scan.nextLine();
                            System.out.print("ID: ");
                            String id = scan.nextLine();
                            System.out.print("Модель: ");
                            String model = scan.nextLine();
                            System.out.print("Тип транспорта: ");
                            String vehicle_type = scan.nextLine();
                            System.out.print("Мощность: ");
                            double power = scan.nextDouble();
                            System.out.print("Цена: ");
                            double price = scan.nextDouble();
                            scan.nextLine();
                            System.out.print("Дата (MM.yyyy): ");
                            SimpleDateFormat format = new SimpleDateFormat("MM.yyyy");
                            format.setLenient(false);
                            Date date = format.parse(scan.nextLine());
                            System.out.print("Скорость: ");
                            double speed = scan.nextDouble();
                            Vehicle vehicle = null;
                            if (type == 1)
                            {
                                System.out.print("Цилиндры: ");
                                int cilindr = scan.nextInt();
                                System.out.print("Пассажирское сиденье (true/false): ");
                                boolean seat = scan.nextBoolean();
                                vehicle = new moto(id, model, vehicle_type, power, price, date, speed, cilindr, seat);
                            }
                            else if (type == 2)
                            {
                                System.out.print("Топливо: ");
                                double fuel = scan.nextDouble();
                                System.out.print("Количество фар: ");
                                int headlights = scan.nextInt();
                                vehicle = new kvadr(id, model, vehicle_type, power, price, date, speed, fuel, headlights);
                            }
                            else if (type == 3)
                            {
                                System.out.print("Топливо: ");
                                double fuel = scan.nextDouble();
                                System.out.print("Пассажирские места: ");
                                int seat = scan.nextInt();
                                vehicle = new moped(id, model, vehicle_type, power, price, date, speed, fuel, seat);
                            }
                            else if (type == 4)
                            {
                                System.out.print("Цилиндры: ");
                                int cilindr = scan.nextInt();
                                System.out.print("Количество фар: ");
                                int headlights = scan.nextInt();
                                vehicle = new skuter(id, model, vehicle_type, power, price, date, speed, cilindr, headlights);
                            }
                            if (vehicle != null)
                            {
                                storage.add(vehicle);
                                xmlFile.writeXml("vehicles.xml", storage);
                                jsonFile.writeJson("vehicles.json", storage);
                                System.out.println(vehicle);
                            }
                            else
                            {
                                System.out.println("Неверный тип");
                            }
                        }
                        catch (Exception e)
                        {
                            System.out.println("Ошибка добавления: " + e.getMessage());
                            scan.nextLine();
                        }
                        break;
                    }
                    case 3:
                        storage.Sort_price();
                        break;
                    case 4:
                        storage.Sort_model();
                        break;
                    case 5:
                    {
                        System.out.print("Введите имя файла: ");
                        String filename = scan.nextLine();
                        fileManager.writeToFile(filename, storage);
                        break;
                    }
                    case 6:
                        try
                        {
                            System.out.println("Введите id транспорта для изменения: ");
                            String id = scan.nextLine();
                            boolean check = false;
                            for (int i = 0; i < storage.getMy_list().size(); i++)
                            {
                                Vehicle vehicle = storage.getMy_list().get(i);
                                if (vehicle.get_id().equals(id))
                                {
                                    check = true;
                                    System.out.print("ID: ");
                                    String old_id = id;
                                    id = scan.nextLine();
                                    System.out.print("Модель: ");
                                    String model = scan.nextLine();
                                    System.out.print("Тип транспорта: ");
                                    String vehicle_type = scan.nextLine();
                                    System.out.print("Мощность: ");
                                    double power = scan.nextDouble();
                                    System.out.print("Цена: ");
                                    double price = scan.nextDouble();
                                    scan.nextLine();
                                    System.out.print("Дата (MM.yyyy): ");
                                    SimpleDateFormat format = new SimpleDateFormat("MM.yyyy");
                                    format.setLenient(false);
                                    Date date = format.parse(scan.nextLine());
                                    System.out.print("Скорость: ");
                                    double speed = scan.nextDouble();
                                    scan.nextLine();
                                    vehicle.set_id(id);
                                    vehicle.set_model(model);
                                    vehicle.set_type(vehicle_type);
                                    vehicle.set_power(power);
                                    vehicle.set_price(price);
                                    vehicle.set_date(date);
                                    vehicle.set_speed(speed);
                                    storage.getMy_Map().remove(old_id);
                                    storage.getMy_Map().put(id, vehicle);
                                break;
                                }
                            }
                            if (!check)
                            {
                                System.out.println("Транспорт с таким ID не найден");
                            }
                        }
                        catch (Exception e)
                        {
                            System.out.println("Ошибка изменения: " + e.getMessage());
                            scan.nextLine();
                        }
                        break;
                    case 12:
                    {
                        System.out.println("1 -- Запись в XML");
                        System.out.println("2 -- Чтение из XML");
                        System.out.print("Выберите действие: ");
                        int act = scan.nextInt();
                        scan.nextLine();
                        System.out.print("Имя файла: ");
                        String f = scan.nextLine();
                        try
                        {
                            if (act == 1)
                            {
                                xmlFile.writeXml(f, storage);
                                System.out.println("XML записан");
                            }
                            else if (act == 2)
                            {
                                xmlFile.printXml(f);
                            }
                            else
                            {
                                System.out.println("Неверное действие");
                            }
                        }
                        catch (Exception e)
                        {
                            System.out.println("Ошибка XML: " + e.getMessage());
                        }
                        break;
                    }
                    case 13:
                    {
                        System.out.println("1 -- Запись в JSON");
                        System.out.println("2 -- Чтение из JSON");
                        System.out.print("Выберите действие: ");
                        int act = scan.nextInt();
                        scan.nextLine();
                        System.out.print("Имя файла: ");
                        String f = scan.nextLine();
                        try
                        {
                            if (act == 1)
                            {
                                jsonFile.writeJson(f, storage);
                                System.out.println("JSON записан");
                            }
                            else if (act == 2)
                            {
                                jsonFile.printJson(f);
                            }
                            else
                            {
                                System.out.println("Неверное действие");
                            }
                        }
                        catch (Exception e)
                        {
                            System.out.println("Ошибка JSON: " + e.getMessage());
                        }
                        break;
                    }
                    case 14:
                    {
                        System.out.println("1 -- MD5 хеш строки");
                        System.out.println("2 -- Зашифровать строку (AES)");
                        System.out.println("3 -- Расшифровать строку (AES)");
                        System.out.print("Выберите действие: ");
                        int act = scan.nextInt();
                        scan.nextLine();
                        try
                        {
                            if (act == 1)
                            {
                                System.out.print("Введите строку: ");
                                String s = scan.nextLine();
                                System.out.println("MD5: " + cryptoFile.md5Hash(s));
                            }
                            else if (act == 2)
                            {
                                System.out.print("Введите строку: ");
                                String s = scan.nextLine();
                                SecretKey key = cryptoFile.generateKey();
                                String enc = cryptoFile.encrypt(s, key);
                                System.out.println("Зашифровано: " + enc);
                                System.out.println("Ключ: " + cryptoFile.keyToString(key));
                            }
                            else if (act == 3)
                            {
                                System.out.print("Введите зашифрованную строку: ");
                                String enc = scan.nextLine();
                                System.out.print("Введите ключ (base64): ");
                                String keyStr = scan.nextLine();
                                SecretKey key = cryptoFile.stringToKey(keyStr);
                                System.out.println("Расшифровано: " + cryptoFile.decrypt(enc, key));
                            }
                            else
                            {
                                System.out.println("Неверное действие");
                            }
                        }
                        catch (Exception e)
                        {
                            System.out.println("Ошибка шифрования: " + e.getMessage());
                        }
                        break;
                    }
                    case 15:
                    {
                        System.out.println("1 -- Заархивировать файл в ZIP");
                        System.out.println("2 -- Разархивировать ZIP");
                        System.out.print("Выберите действие: ");
                        int act = scan.nextInt();
                        scan.nextLine();
                        try
                        {
                            if (act == 1)
                            {
                                System.out.print("Исходный файл: ");
                                String src = scan.nextLine();
                                System.out.print("ZIP файл: ");
                                String zip = scan.nextLine();
                                archiveFile.zipFile(src, zip);
                            }
                            else if (act == 2)
                            {
                                System.out.print("ZIP файл: ");
                                String zip = scan.nextLine();
                                System.out.print("Папка назначения: ");
                                String dest = scan.nextLine();
                                archiveFile.unzipFile(zip, dest);
                            }
                            else
                            {
                                System.out.println("Неверное действие");
                            }
                        }
                        catch (Exception e)
                        {
                            System.out.println("Ошибка архивации: " + e.getMessage());
                        }
                        break;
                    }
                    case 16:
                    {
                        try
                        {
                            System.out.println("1 -- moto");
                            System.out.println("2 -- kvadr");
                            System.out.println("3 -- moped");
                            System.out.println("4 -- skuter");
                            int type = scan.nextInt();
                            scan.nextLine();
                            System.out.print("ID: ");
                            String id = scan.nextLine();
                            System.out.print("Модель: ");
                            String model = scan.nextLine();
                            System.out.print("Тип транспорта: ");
                            String vehicle_type = scan.nextLine();
                            System.out.print("Мощность: ");
                            double power = scan.nextDouble();
                            System.out.print("Цена: ");
                            double price = scan.nextDouble();
                            scan.nextLine();
                            System.out.print("Дата (MM.yyyy): ");
                            SimpleDateFormat format = new SimpleDateFormat("MM.yyyy");
                            format.setLenient(false);
                            Date date = format.parse(scan.nextLine());
                            System.out.print("Скорость: ");
                            double speed = scan.nextDouble();
                            VehicleBuilder builder = null;
                            if (type == 1)
                            {
                                MotoBuilder motoBuilder = new MotoBuilder();
                                builder = motoBuilder;
                                builder.reset();
                                System.out.print("Цилиндры: ");
                                int cilindr = scan.nextInt();
                                System.out.print("Пассажирское сиденье (true/false): ");
                                boolean seat = scan.nextBoolean();
                                motoBuilder.setCilindr(cilindr);
                                motoBuilder.setPacangerSeet(seat);
                            }
                            else if (type == 2)
                            {
                                KvadrBuilder kvadrBuilder = new KvadrBuilder();
                                builder = kvadrBuilder;
                                builder.reset();
                                System.out.print("Топливо: ");
                                double fuel = scan.nextDouble();
                                System.out.print("Количество фар: ");
                                int headlights = scan.nextInt();
                                kvadrBuilder.setFuel(fuel);
                                kvadrBuilder.setHeadlights(headlights);
                            }
                            else if (type == 3)
                            {
                                ModepBuilder mopedBuilder = new ModepBuilder();
                                builder = mopedBuilder;
                                builder.reset();
                                System.out.print("Топливо: ");
                                double fuel = scan.nextDouble();
                                System.out.print("Пассажирские места: ");
                                int seat = scan.nextInt();
                                mopedBuilder.setFuel(fuel);
                                mopedBuilder.setPacangerSeet(seat);
                            }
                            else if (type == 4)
                            {
                                ScuterBuilder skuterBuilder = new ScuterBuilder();
                                builder = skuterBuilder;
                                builder.reset();
                                System.out.print("Цилиндры: ");
                                int cilindr = scan.nextInt();
                                System.out.print("Количество фар: ");
                                int headlights = scan.nextInt();
                                skuterBuilder.setCilindr(cilindr);
                                skuterBuilder.setHeadlights(headlights);
                            }
                            if (builder != null)
                            {
                                builder.setId(id);
                                builder.setModel(model);
                                builder.setType(vehicle_type);
                                builder.setPower(power);
                                builder.setPrice(price);
                                builder.setDate(date);
                                builder.setSpeed(speed);
                                Vehicle vehicle = builder.getResult();
                                storage.add(vehicle);
                                System.out.println(vehicle);
                            }
                            else
                            {
                                System.out.println("Неверный тип");
                            }
                        }
                        catch (Exception e)
                        {
                            System.out.println("Ошибка добавления: " + e.getMessage());
                            scan.nextLine();
                        }
                        break;
                    }
                    default:
                        System.out.println("Неверный выбор");
                }
            }
        }
    }
