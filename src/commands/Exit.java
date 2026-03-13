package commands;


import managers.CommandManager;
import managers.IOManager;

/**
 * Команда 'exit' завершает программу без сохранения коллекции в файл
 */

public class Exit extends AbstractCommand{

    private final CommandManager commandManager;
    private final IOManager ioManager;

    public Exit(CommandManager commandManager, IOManager ioManager){
        super("exit","завершить программу (без сохранения в файл)");
        this.commandManager = commandManager;
        this.ioManager = ioManager;
    }

    @Override
    public void execute(String[] args) {
        if(args.length != 0){
            ioManager.println("exit не принимает аргументов");
            return;
        }
        ioManager.println("Завершение программы");
        commandManager.stop();
    }
}
