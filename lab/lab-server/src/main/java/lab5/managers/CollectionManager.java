package lab5.managers;

import lab5.common.dto.CollectionResponse;
import lab5.common.models.*;
import java.time.LocalDateTime;
import java.util.*;

/**
 * Класс оперирующий коллекцией
 */

public class CollectionManager {

    private LinkedHashSet<HumanBeing> collection = new LinkedHashSet<>();
    private long nextId = 1;


    public LinkedHashSet<HumanBeing> getCollection(){
        return collection;
    }

    public CollectionResponse getAll(){
        if(collection.isEmpty()){
            return new CollectionResponse(Collections.emptyList(),"Коллекция пуста!");
        }
        return new CollectionResponse(new ArrayList<>(collection),"Элементы коллекции: ");
    }

    public CollectionResponse removeById(long id){
        HumanBeing human = findById(id);
        if(human == null){
            return new CollectionResponse(Collections.emptyList(), "Элемент с таким id не найден");
        }
        else {
            collection.remove(human);
            return new CollectionResponse(Collections.singletonList(human),"Элемент успешно удален");
        }
    }

    public CollectionResponse clear(){
        collection.clear();
        return new CollectionResponse(Collections.emptyList(),"Коллекция очищена");
    }

    public boolean isEmpty(){
        return collection.isEmpty();
    }

    public CollectionResponse updateById(long id, HumanBeing newHuman) {
        HumanBeing oldHuman = findById(id);
        if (oldHuman == null){
            return new CollectionResponse(Collections.emptyList(), "Элемент с таким id не найден");
        }

        newHuman.setId(oldHuman.getId());
        newHuman.setCreationDate(oldHuman.getCreationDate());

        collection.remove(oldHuman);
        collection.add(newHuman);
        return new CollectionResponse(Collections.singletonList(newHuman),"Объект успешно обновлен");
    }

    public CollectionResponse add(HumanBeing human) {
        human.setCreationDate(LocalDateTime.now());
        long id = human.getId();
        if (id >= nextId) {
            nextId = id + 1;
        }
        human.setId(nextId++);
        collection.add(human);
        return new CollectionResponse(Collections.singletonList(human),"Объект успешно добавлен");
    }

    public void addFromCsv(HumanBeing human){
        long id = human.getId();
        if (id <= 0){
            id = nextId++;
            human.setId(id);
        }
        else if(id >= nextId){
            nextId = id + 1;
        }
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
    public CollectionResponse removeGreater(double impactSpeed) {
        Iterator<HumanBeing> iterator = collection.iterator();
        List<HumanBeing> removed = new ArrayList<>();

        while(iterator.hasNext()) {
            HumanBeing human = iterator.next();
            if(human.getImpactSpeed() > impactSpeed) {
                iterator.remove();
                removed.add(human);
            }
        }
        if(removed.isEmpty()){
            return new CollectionResponse(removed, "Элементы с ImpactSpeed больше " + impactSpeed + " не найдены");
        }

        return new CollectionResponse(removed,"Удалено объектов: " + removed.size());
    }
    public CollectionResponse removeLower(double impactSpeed) {
        Iterator<HumanBeing> iterator = collection.iterator();
        List<HumanBeing> removed = new ArrayList<>();

        while(iterator.hasNext()) {
            HumanBeing human = iterator.next();
            if(human.getImpactSpeed() < impactSpeed) {
                iterator.remove();
                removed.add(human);
            }
        }

        if(removed.isEmpty()){
            return new CollectionResponse(removed,"Элементы с ImpactSpeed меньше " + impactSpeed + " не найдены");
        }
        return new CollectionResponse(removed,"Удалено объектов: " + removed.size());
    }

    public Map<Boolean, Integer> countByRealHero() {
        Map<Boolean, Integer> map = new HashMap<>();
        for(HumanBeing h : collection) {
            Boolean key = h.getRealHero();
            map.put(key, map.getOrDefault(key, 0) + 1);
        }
        return map;
    }

    public CollectionResponse filterGreaterThanSoundtrack(String soundtrack) {
        List<HumanBeing> result = new ArrayList<>();
        for (HumanBeing h : collection) {
            if (h.getSoundtrackName() != null && h.getSoundtrackName().compareToIgnoreCase(soundtrack) > 0) {
                result.add(h);
            }
        }
        if(result.isEmpty()){
            return new CollectionResponse(result,"Элементы с заданным soundtrackName не найдены");
        }
        else{
            return new CollectionResponse(result,"Найденные элементы");
        }
    }

    public CollectionResponse countByImpactSpeed(double impactSpeed){
        if(collection.isEmpty()){
            return new CollectionResponse(Collections.emptyList(),"Коллекция пуста!");
        }
        int count = 0;
        for(HumanBeing h : collection){
            if(h.getImpactSpeed() == impactSpeed){
                count++;
            }
        }
        return new CollectionResponse(Collections.emptyList(),"Количество человек с ImpactSpeed: " + impactSpeed + " равно " + count);
    }

    public String getCollectionType(){
        return collection.getClass().getName();
    }

    public int getSize(){
        return collection.size();
    }

    public HumanBeing getMinImpactSpeed(){

        HumanBeing minHuman = null;
        for(HumanBeing h : collection){
            if(minHuman == null || h.getImpactSpeed() < minHuman.getImpactSpeed()){
                minHuman = h;
            }
        }
        return minHuman;
    }

    public CollectionResponse addIfMin(HumanBeing human){
        HumanBeing min = getMinImpactSpeed();
        if(min == null || human.getImpactSpeed() < min.getImpactSpeed()){
            add(human);
            return new CollectionResponse(Collections.emptyList(), "Добавлено");
        }
        return new CollectionResponse(Collections.emptyList(), "Не добавлено");
    }
}
