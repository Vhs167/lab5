package lab5.commands;


import lab5.common.dto.CollectionResponse;
import lab5.common.dto.Request;
import lab5.common.exceptions.MustBeNotEmptyException;
import lab5.managers.CommandManager;

import java.util.Collections;

/**
 * Команда 'execute_script' считывает и исполняет файл в формате csv
 */

public class ExecuteScript extends AbstractCommand{

    private final CommandManager commandManager;

    public ExecuteScript(CommandManager commandManager){
        super("execute_script file_name","считать и исполнить скрипт из указанного файла. В скрипте содержатся команды в таком же виде, в котором их вводит пользователь в интерактивном режиме.");
        this.commandManager = commandManager;
    }
    @Override
    public CollectionResponse execute(Request request) {
        if (request.getArgs().length != 1) {
            throw new MustBeNotEmptyException("Необходимо указать имя файла.");
        }
        commandManager.executeScript(request.getArgs()[0]);
        return new CollectionResponse(Collections.emptyList(),"Скрипт запущен");
    }
}
