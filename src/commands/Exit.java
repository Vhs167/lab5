package commands;


import managers.CommandManager;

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
    public void execute(String[] args) {
        if(args.length != 0){
            System.out.println("exit не принимает аргументов");
            return;
        }
        System.out.println("Завершение программы");
        commandManager.stop();
    }
}
