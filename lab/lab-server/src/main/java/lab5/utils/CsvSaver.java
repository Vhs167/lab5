package lab5.utils;

import lab5.common.dto.CollectionResponse;
import lab5.common.models.HumanBeing;
import lab5.managers.CollectionManager;

import java.io.PrintWriter;
import java.util.Collections;

public class CsvSaver {

    private final CollectionManager collectionManager;

    public CsvSaver(CollectionManager collectionManager){
        this.collectionManager = collectionManager;
    }

    public CollectionResponse save(String fileName){
        try(PrintWriter writer = new PrintWriter(fileName)){
            writer.println("id,name,coordX,coordY,creationDate,realHero,hasToothpick,impactSpeed,soundtrackName,minutesOfWaiting,mood,carCool");
            for(HumanBeing h: collectionManager.getCollection()){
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
            return new CollectionResponse(Collections.emptyList(),"Коллекция успешно сохранена в " + fileName);

        }catch (Exception e) {
            return new CollectionResponse(Collections.emptyList(),"Ошибка при сохранении: " + e.getMessage());
        }
    }
}
