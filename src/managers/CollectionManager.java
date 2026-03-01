package managers;

import Utils.DateUtils;
import models.*;

import java.io.File;
import java.io.PrintWriter;
import java.time.LocalDateTime;
import java.util.*;

/**
 * Класс оперирующий коллекцией
 */

public class CollectionManager {

    LinkedHashSet<HumanBeing> collection = new LinkedHashSet<>();
    private long nextId = 1;

    public void show(){
        for(HumanBeing h: collection){
            System.out.println(h);
        }
    }

    public void removeById(long id){
        Iterator<HumanBeing> iterator = collection.iterator();

        while (iterator.hasNext()) {
            HumanBeing h = iterator.next();
            if (h.getId() == id) {
                iterator.remove();
                System.out.println("Элемент удалён.");
                return;
            }
        }

        System.out.println("Элемент с таким id не найден.");
    }

    public void clear(){
        collection.clear();
    }

    public boolean isEmpty(){
        return collection.isEmpty();
    }

    public Map<Boolean, Integer> groupCountingByRealHero(){
        Map<Boolean, Integer> map = new HashMap<>();

        for(HumanBeing h: collection){
            Boolean key = h.getRealHero();
            map.put(key, map.getOrDefault(key, 0) + 1);
        }
        System.out.println("Количество настоящих героев и не героев: " + map);
        return map;

    }

    public int countByImpactSpeed(double impactSpeed){
        int count = 0;
        for(HumanBeing h : collection){
            if(h.getImpactSpeed() == impactSpeed){
                count++;
            }
        }
        return count;
    }
    public void add(HumanBeing human) {
        human.setId(nextId++);
        human.setCreationDate(LocalDateTime.now());
        collection.add(human);
    }

    public HumanBeing findById(long id){
        for(HumanBeing h : collection){
            if(h.getId() == id){
                return h;
            }
        }
        return null;
    }

    public boolean updateId(long id, HumanBeing human){
        HumanBeing oldHuman = findById(id);

        if(oldHuman == null){
            return false;
        }

        human.setId(oldHuman.getId());
        human.setCreationDate(oldHuman.getCreationDate());

        collection.remove(oldHuman);
        collection.add(human);

        return true;
    }

    public boolean addIfMin(HumanBeing human){
        if(collection.isEmpty()){
            collection.add(human);
            return true;
        }

        HumanBeing minHuman = Collections.min(collection, Comparator.comparingDouble(HumanBeing::getImpactSpeed));
        if(human.getImpactSpeed() < minHuman.getImpactSpeed()){
            add(human);
            return true;
        }
        else{
            return false;
        }

    }
    public int removeGreater(double impactSpeed){
        int removedCount = 0;

        Iterator<HumanBeing> iterator = collection.iterator();
        while(iterator.hasNext()){

            if(iterator.next().getImpactSpeed() > impactSpeed){
                iterator.remove();
                removedCount++;
            }
        }return removedCount;
    }
    public int removeLower(double impactSpeed) {
        int removedCount = 0;
        Iterator<HumanBeing> iterator = collection.iterator();

        while (iterator.hasNext()) {

            if (iterator.next().getImpactSpeed() < impactSpeed) {
                iterator.remove();
                removedCount++;
            }
        }
        return removedCount;
    }

    public List<HumanBeing> filterGreaterSoundtrack(String soundtrack){
        List<HumanBeing> result = new ArrayList<>();

        for(HumanBeing h: collection){
            if(h.getSoundtrackName().compareToIgnoreCase(soundtrack) > 0 ){
                result.add(h);
            }
        }
        for (HumanBeing h : result) {
            System.out.println(h);
        }

        return result;
    }
    public void info() {

        System.out.println("Тип коллекции: " + collection.getClass().getName());
        DateUtils.printeDate();
        System.out.println("Количество элементов: " + collection.size());
    }

    /**
     * Метод сохранения коллекции в csv файл
     * @param fileName
     */
    public void save(String fileName){
        try(PrintWriter writer = new PrintWriter(fileName)){
            writer.println("id,name,coordX,coordY,creationDate,realHero,hasToothpick,impactSpeed,soundtrackName,minutesOfWaiting,mood,carCool");
            for(HumanBeing h: collection){
                String line = h.getId() + "," +
                        h.getName() + "," +
                        h.getCoordinates().getX() + "," +
                        h.getCoordinates().getY() + "," +
                        h.getCreationDate() + "," +
                        h.getRealHero() + "," +
                        h.getHasToothpick() + "," +
                        h.getImpactSpeed() + "," +
                        h.getSoundtrackName() + "," +
                        h.getMinutesOfWaiting() + "," +
                        (h.getMood() != null ? h.getMood() : "") + "," +
                        (h.getCar() != null && h.getCar().getCool() != null ? h.getCar().getCool() : "" );

                writer.println(line);
                }
            System.out.println("Коллекция успешно сохранена в " + fileName);
            }catch (Exception e) {
            System.out.println("Ошибка при сохранении: " + e.getMessage());
            }

    }

    /**
     * Метод для считывания данных из csv файла
     * @param fileName
     */
    public void loadFromFile(String fileName) {
        File file = new File(fileName);
        Scanner scanner = null;

        if (!file.exists() || !file.canRead()) {
            System.out.println("Ошибка: файл не найден или недоступен для чтения");
            return;
        }

        try {
            scanner = new Scanner(file);

            if (!scanner.hasNextLine()) return;
            scanner.nextLine();

            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                String[] tokens = line.split(",", -1);

                if (tokens.length < 12) {
                    System.out.println("Пропущена строка с некорректным форматом: " + line);
                    continue;
                }

                try {
                    long id = Long.parseLong(tokens[0]);
                    String name = tokens[1];
                    int x = Integer.parseInt(tokens[2]);
                    float y = Float.parseFloat(tokens[3]);
                    LocalDateTime creationDate = LocalDateTime.parse(tokens[4]);
                    Boolean realHero = Boolean.parseBoolean(tokens[5]);
                    boolean hasToothpick = Boolean.parseBoolean(tokens[6]);
                    double impactSpeed = Double.parseDouble(tokens[7]);
                    String soundtrackName = tokens[8];
                    double minutesOfWaiting = Double.parseDouble(tokens[9]);
                    Mood mood = tokens[10].isEmpty() ? null : Mood.valueOf(tokens[10]);
                    Car car = new Car(tokens[11].isEmpty() ? null : Boolean.parseBoolean(tokens[11]));

                    HumanBeing human = new HumanBeing(
                            id,
                            name,
                            new Coordinates(x, y),
                            creationDate,
                            realHero,
                            hasToothpick,
                            impactSpeed,
                            soundtrackName,
                            minutesOfWaiting,
                            mood,
                            car
                    );

                    collection.add(human);

                    if (id >= nextId) {
                        nextId = id + 1;
                    }

                } catch (Exception e) {
                    System.out.println("Ошибка при чтении строки: " + line + " (" + e.getMessage() + ")");
                }
            }

            System.out.println("Коллекция успешно загружена из файла: " + fileName);

        } catch (Exception e) {
            System.out.println("Ошибка при чтении файла: " + e.getMessage());
        } finally {
            if (scanner != null) {
                scanner.close();
            }
        }
    }



}
