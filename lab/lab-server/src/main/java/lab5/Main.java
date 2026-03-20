package lab5;

import lab5.utils.*;
import lab5.managers.*;

/**
 * Главный класс приложения.
 * Отвечает за инициализацию менеджеров и запуск командного цикла.
 */

class Main{
    public static void main(String[] args){


        CollectionManager collectionManager = new CollectionManager();
        IOManager ioManager = new IOManager();
        CsvSaver csvSaver = new CsvSaver(collectionManager);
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