package commands;

import managers.CommandManager;
import managers.IOManager;

import java.util.Map;

/**
 * Команда 'help' выводит справку по командам
 */


public class Help extends AbstractCommand{

    private final CommandManager commandManager;
    private final IOManager ioManager;

    public Help(CommandManager commandManager, IOManager ioManager){
        super("help","вывести справку по доступным командам");
        this.commandManager = commandManager;
        this.ioManager = ioManager;
    }

    @Override
    public void execute(String[] args) {
        if(args.length != 0){
            ioManager.println("help не принимает аргументов!");
        }
        ioManager.println("Список доступных команд:");

        for(Map.Entry<String, Command> entry : commandManager.getCommands().entrySet()){
            String name = entry.getKey();
            Command command = entry.getValue();

            ioManager.println("-" + name + " : " + command.getDescription());

        }
    }
}
