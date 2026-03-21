package lab5.commands;


import lab5.common.dto.CollectionResponse;
import lab5.common.dto.Request;
import lab5.managers.CommandManager;


import java.util.Collections;

/**
 * Команда 'exit' завершает программу без сохранения коллекции в файл
 */

public class Exit extends AbstractCommand{

    private final CommandManager commandManager;

    public Exit(CommandManager commandManager){
        super("exit","завершить программу (без сохранения в файл)");
        this.commandManager = commandManager;

    }

    @Override
    public CollectionResponse execute(Request request) {
        if(request.getArgs().length != 0){
            throw new IllegalArgumentException("exit не принимает аргументов");
        }
        commandManager.stop();
        return new CollectionResponse(Collections.emptyList(),"Завершение программы");
    }
}
