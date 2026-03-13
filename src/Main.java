import Utils.CsvLoader;
import Utils.CsvSaver;
import managers.CollectionManager;
import managers.CommandManager;
import managers.IOManager;

/**
 * Главный класс приложения.
 * Отвечает за инициализацию менеджеров и запуск командного цикла.
 */

class Main{
    public static void main(String[] args){


        CollectionManager collectionManager = new CollectionManager();
        IOManager ioManager = new IOManager();
        CsvSaver csvSaver = new CsvSaver(collectionManager, ioManager);
        CommandManager commandManager = new CommandManager(collectionManager, ioManager, csvSaver);
        CsvLoader csvLoader = new CsvLoader(collectionManager, ioManager);

        csvLoader.loadFromFile();

        while (commandManager.isRunning()){
            if(!ioManager.isScriptMode()){
                System.out.print("> ");
            }

            String line = ioManager.readLine();
            if(line == null) break;

            commandManager.executeCommand(line);
        }
    }
}