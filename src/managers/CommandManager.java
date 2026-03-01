package managers;

import commands.*;
import java.util.HashMap;
import java.util.Map;

/**
 * Класс оперирует командами
 */


public class CommandManager {

    private final Map<String, Command> commands = new HashMap<>();

    private boolean running = true;

    public CommandManager(CollectionManager collectionManager, InputManager inputManager){

        commands.put("show", new Show(collectionManager));
        commands.put("clear", new Clear(collectionManager));
        commands.put("remove_by_id", new RemoveById(collectionManager));
        commands.put("exit", new Exit(this));
        commands.put("group_counting_by_real_hero", new GroupByRealHero(collectionManager));
        commands.put("count_by_impact_speed", new CountByImpactSpeed(collectionManager));
        commands.put("add", new Add(collectionManager, inputManager));
        commands.put("update", new UpdateId(collectionManager,inputManager));
        commands.put("add_if_min", new AddIfMin(collectionManager,inputManager));
        commands.put("remove_greater", new RemoveGreater(collectionManager));
        commands.put("remove_lower", new RemoveLower(collectionManager));
        commands.put("filter_greater_than_soundtrack_name", new FilterGreaterSoundtrack(collectionManager));
        commands.put("info", new Info(collectionManager));
        commands.put("save", new Save(collectionManager));
        commands.put("execute_script", new ExecuteScript(inputManager));
        commands.put("help", new Help(this));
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
     * @param line
     */
    public void executeCommand(String line) {

        if (line == null || line.isEmpty()) return;

        String[] parts = line.trim().split("\\s+");

        String commandName = parts[0];

        String[] args = new String[parts.length - 1];
        System.arraycopy(parts, 1, args, 0, args.length);

        Command command = commands.get(commandName);

        if (command == null) {
            System.out.println("Неизвестная команда: " + commandName);
            return;
        }
        try {
            command.execute(args);
        } catch (Exception e) {
            System.out.println(e.getMessage());;
        }
    }
}
