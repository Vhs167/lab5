package lab5.managers;

import lab5.utils.CsvSaver;
import lab5.commands.*;
import lab5.common.dto.CollectionResponse;
import lab5.common.exceptions.ScriptRecursionException;
import lab5.common.models.HumanBeing;


import java.io.FileNotFoundException;
import java.util.*;

/**
 * Класс оперирует командами
 */


public class CommandManager {

    private final Map<String, Command> commands = new HashMap<>();
    private final Set<String> executingScripts = new HashSet<>();

    private boolean running = true;
    private final IOManager ioManager;

    public CommandManager(CollectionManager collectionManager, IOManager ioManager, CsvSaver csvSaver){

        commands.put("show", new Show(collectionManager));
        commands.put("clear", new Clear(collectionManager));
        commands.put("remove_by_id", new RemoveById(collectionManager));
        commands.put("exit", new Exit(this));
        commands.put("group_counting_by_real_hero", new GroupByRealHero(collectionManager));
        commands.put("count_by_impact_speed", new CountByImpactSpeed(collectionManager));
        commands.put("add", new Add(collectionManager, ioManager));
        commands.put("update", new UpdateById(collectionManager, ioManager));
        commands.put("add_if_min", new AddIfMin(collectionManager, ioManager));
        commands.put("remove_greater", new RemoveGreater(collectionManager));
        commands.put("remove_lower", new RemoveLower(collectionManager));
        commands.put("filter_greater_than_soundtrack_name", new FilterGreaterSoundtrack(collectionManager));
        commands.put("info", new Info(collectionManager));
        commands.put("save", new Save(csvSaver));
        commands.put("execute_script", new ExecuteScript(this));
        commands.put("help", new Help(this));
        this.ioManager = ioManager;
    }

    public Map<String, Command> getCommands(){
        return commands;
    }

    public boolean isRunning(){
        return running;
    }

    public void stop(){
        running = false;
    }

    /**
     * Выполняет команду, введённую пользователем в виде строки
     */
    public void executeCommand(String line) {

        if (line == null || line.isEmpty()) return;

        String[] parts = line.trim().split("\\s+");

        String commandName = parts[0];

        String[] args = new String[parts.length - 1];
        System.arraycopy(parts, 1, args, 0, args.length);

        Command command = commands.get(commandName);

        if (command == null) {
            ioManager.println("Неизвестная команда: " + commandName);
            return;
        }
        try {
            CollectionResponse response = command.execute(args);
            ioManager.println(response.getMessage());
            if(!response.getCollection().isEmpty()) {
                for (HumanBeing h : response.getCollection()) {
                    ioManager.println(h);
                }
            }
        } catch(Exception e){
            ioManager.printError(e.getMessage());
        }

    }
    public void executeScript(String fileName){

        if(executingScripts.contains(fileName)){
            throw new ScriptRecursionException(fileName);
        }

        try{
            executingScripts.add(fileName);
            ioManager.setInput(fileName);
            ioManager.println("Выполнение скрипта: " + fileName);
        } catch (FileNotFoundException e) {
            ioManager.println("Файл не найден " + fileName);
        }
    }
}
