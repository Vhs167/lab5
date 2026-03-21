package lab5.commands;

import lab5.common.dto.Request;
import lab5.common.utils.DateUtils;
import lab5.common.dto.CollectionResponse;
import lab5.managers.CollectionManager;

import java.util.Collections;

/**
 * Команда 'info' выводит информацию о коллекции
 */

public class Info extends AbstractCommand{

    private final CollectionManager collectionManager;

    public Info(CollectionManager collectionManager){
        super("info","вывести в стандартный поток вывода информацию о коллекции (тип, дата инициализации, количество элементов и т.д.)");
        this.collectionManager = collectionManager;
    }

    @Override
    public CollectionResponse execute(Request request) {
        if(request.getArgs().length !=0){
            throw new IllegalArgumentException("команда info не принимает аргументов!");
        }
        StringBuilder sb = new StringBuilder();

        sb.append("Тип коллекци: ");
        sb.append(collectionManager.getCollectionType());
        sb.append("\n");

        sb.append("Дата инициализации: ");
        sb.append(DateUtils.getDate());
        sb.append("\n");

        sb.append("Количество элементов: ");
        sb.append(collectionManager.getSize());

        return new CollectionResponse(Collections.emptyList(), sb.toString());
    }
}
