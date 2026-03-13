package Utils;

import managers.CollectionManager;
import managers.IOManager;
import models.HumanBeing;

import java.io.PrintWriter;

public class CsvSaver {

    private final CollectionManager collectionManager;
    private final IOManager ioManager;

    public CsvSaver(CollectionManager collectionManager, IOManager ioManager){
        this.collectionManager = collectionManager;
        this.ioManager = ioManager;
    }

    public void save(String fileName){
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
            ioManager.println("Коллекция успешно сохранена в " + fileName);
        }catch (Exception e) {
            ioManager.println("Ошибка при сохранении: " + e.getMessage());
        }
    }
}
