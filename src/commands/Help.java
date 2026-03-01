package commands;

import managers.CommandManager;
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
    public void execute(String[] args) {
        if(args.length != 0){
            System.out.println("help не принимает аргументов!");
        }
        System.out.println("Список доступных команд:");

        for(Map.Entry<String, Command> entry : commandManager.getCommands().entrySet()){
            String name = entry.getKey();
            Command command = entry.getValue();

            System.out.println("-" + name + " : " + command.getDescription());

        }
    }
}
