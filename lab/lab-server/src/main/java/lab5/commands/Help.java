package lab5.commands;

import lab5.common.dto.CollectionResponse;
import lab5.common.dto.Request;
import lab5.managers.CommandManager;

import java.util.Collections;
import java.util.Map;

/**
 * Команда 'help' выводит справку по командам
 */


public class Help extends AbstractCommand{

    private final CommandManager commandManager;

    public Help(CommandManager commandManager){
        super("help","вывести справку по доступным командам");
        this.commandManager = commandManager;
    }

    @Override
    public CollectionResponse execute(Request request) {
        if(request.getArgs().length != 0){
            throw new IllegalArgumentException("help не принимает аргументов!");
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Список доступных команд: \n");

        for(Map.Entry<String, Command> entry : commandManager.getCommands().entrySet()){
            String name = entry.getKey();
            Command command = entry.getValue();

            sb.append("-");
            sb.append(name);
            sb.append(" : ");
            sb.append(command.getDescription());
            sb.append("\n");

        }
        return new CollectionResponse(Collections.emptyList(), sb.toString());
    }
}
