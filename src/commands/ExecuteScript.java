package commands;


import managers.InputManager;

/**
 * Команда 'execute_script' считывает и исполняет файл в формате csv
 */

public class ExecuteScript extends AbstractCommand{

    private final InputManager inputManager;

    public ExecuteScript(InputManager inputManager){
        super("execute_script file_name","считать и исполнить скрипт из указанного файла. В скрипте содержатся команды в таком же виде, в котором их вводит пользователь в интерактивном режиме.");
        this.inputManager = inputManager;
    }
    @Override
    public void execute(String[] args) {
        if (args.length == 0) {
            System.out.println("Необходимо указать имя файла.");
            return;
        }
        inputManager.executeScript(args[0]);
    }
}
