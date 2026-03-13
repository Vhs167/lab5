package managers;

import Utils.CsvSaver;
import commands.*;
import java.util.HashMap;
import java.util.Map;

/**
 * Класс оперирует командами
 */


public class CommandManager {

    private final Map<String, Command> commands = new HashMap<>();

    private boolean running = true;
    private final IOManager ioManager;

    public CommandManager(CollectionManager collectionManager, IOManager ioManager, CsvSaver csvSaver){

        commands.put("show", new Show(collectionManager, ioManager));
        commands.put("clear", new Clear(collectionManager, ioManager));
        commands.put("remove_by_id", new RemoveById(collectionManager, ioManager));
        commands.put("exit", new Exit(this, ioManager));
        commands.put("group_counting_by_real_hero", new GroupByRealHero(collectionManager, ioManager));
        commands.put("count_by_impact_speed", new CountByImpactSpeed(collectionManager, ioManager));
        commands.put("add", new Add(collectionManager, ioManager));
        commands.put("update", new UpdateById(collectionManager, ioManager));
        commands.put("add_if_min", new AddIfMin(collectionManager, ioManager));
        commands.put("remove_greater", new RemoveGreater(collectionManager, ioManager));
        commands.put("remove_lower", new RemoveLower(collectionManager, ioManager));
        commands.put("filter_greater_than_soundtrack_name", new FilterGreaterSoundtrack(collectionManager, ioManager));
        commands.put("info", new Info(collectionManager, ioManager));
        commands.put("save", new Save(csvSaver,ioManager));
        commands.put("execute_script", new ExecuteScript(ioManager));
        commands.put("help", new Help(this,ioManager));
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
            command.execute(args);
        } catch (IllegalArgumentException e) {
            ioManager.println(e.getMessage());
        }
    }
}
