package lab5;

import lab5.common.dto.Request;
import lab5.factory.RequestBuilder;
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

        RequestBuilder requestBuilder = new RequestBuilder(ioManager);

        while (commandManager.isRunning()) {
            try{
                Request request = requestBuilder.buildRequest();
                if (request == null) {
                    continue;
                }
            commandManager.executeCommand(request);
        }catch (Exception e){
            ioManager.printError("Произошла ошибка: " + e.getMessage());
            }
        }
    }
}