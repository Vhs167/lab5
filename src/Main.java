import exceptions.EnvironmentVariableNotSetException;
import managers.CollectionManager;
import managers.CommandManager;
import managers.InputManager;

/**
 * Главный класс приложения.
 * Отвечает за инициализацию менеджеров и запуск командного цикла.
 */

class Main{
    public static void main(String[] args){
        String fileName = System.getenv("COLLECTION_FILE");

        if (fileName == null || fileName.isEmpty()) {
            throw new EnvironmentVariableNotSetException("Не задана переменная окружения");
        }

        CollectionManager collectionManager = new CollectionManager();
        collectionManager.loadFromFile(fileName);

        InputManager inputManager = new InputManager();
        CommandManager commandManager = new CommandManager(collectionManager, inputManager);

        while (commandManager.isRunning()){
            if(!inputManager.isScriptMode()){
                System.out.print("> ");
            }

            String line = inputManager.readLine();
            if(line == null) break;

            commandManager.executeCommand(line);
        }
    }
}