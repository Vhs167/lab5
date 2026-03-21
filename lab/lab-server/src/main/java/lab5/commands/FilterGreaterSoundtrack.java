package lab5.commands;

import lab5.common.dto.CollectionResponse;
import lab5.common.dto.Request;
import lab5.managers.CollectionManager;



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
    public CollectionResponse execute(Request request) {

        if(request.getArgs().length == 0){
            throw new IllegalArgumentException("Необходимо указать soundTrackName");
        }
        String soundtrack = request.getArgs()[0];

        return collectionManager.filterGreaterThanSoundtrack(soundtrack);
    }
}
