package commands;

import managers.CollectionManager;

/**
 * Команда 'filter_greater_than_soundtrack_name' выводит элементы, значение поля soundtrackName которых больше заданного
 */

public class FilterGreaterSoundtrack extends AbstractCommand{

    private final CollectionManager collectionManager;

    public FilterGreaterSoundtrack(CollectionManager collectionManager){
        super("filter_greater_than_soundtrack_name soundtrackName","вывести элементы, значение поля soundtrackName которых больше заданного");
        this.collectionManager = collectionManager;
    }

    @Override
    public void execute(String[] args) {

        if(args.length == 0){
            System.out.println("Необходимо указать soundTrackName");
            return;
        }
        collectionManager.filterGreaterSoundtrack(args[0]);
    }
}
