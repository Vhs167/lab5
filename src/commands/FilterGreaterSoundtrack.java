package commands;

import managers.CollectionManager;
import managers.IOManager;
import models.HumanBeing;


/**
 * Команда 'filter_greater_than_soundtrack_name' выводит элементы, значение поля soundtrackName которых больше заданного
 */

public class FilterGreaterSoundtrack extends AbstractCommand{

    private final CollectionManager collectionManager;
    private final IOManager ioManager;

    public FilterGreaterSoundtrack(CollectionManager collectionManager, IOManager ioManager){
        super("filter_greater_than_soundtrack_name soundtrackName","вывести элементы, значение поля soundtrackName которых больше заданного");
        this.collectionManager = collectionManager;
        this.ioManager = ioManager;
    }

    @Override
    public void execute(String[] args) {

        if(args.length == 0){
            ioManager.println("Необходимо указать soundTrackName");
            return;
        }
        String soundtrack = args[0];

        for(HumanBeing h : collectionManager.filterGreaterThanSoundtrack(soundtrack).getCollection()){
            ioManager.println(h);
        }
    }
}
