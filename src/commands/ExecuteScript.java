package commands;


import managers.IOManager;

/**
 * Команда 'execute_script' считывает и исполняет файл в формате csv
 */

public class ExecuteScript extends AbstractCommand{

    private final IOManager ioManager;

    public ExecuteScript(IOManager ioManager){
        super("execute_script file_name","считать и исполнить скрипт из указанного файла. В скрипте содержатся команды в таком же виде, в котором их вводит пользователь в интерактивном режиме.");
        this.ioManager = ioManager;
    }
    @Override
    public void execute(String[] args) {
        if (args.length == 0) {
            ioManager.println("Необходимо указать имя файла.");
            return;
        }
        ioManager.executeScript(args[0]);
    }
}
