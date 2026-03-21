package lab5.utils;

import lab5.common.exceptions.EnvironmentVariableNotSetException;
import lab5.managers.CollectionManager;
import lab5.managers.IOManager;
import lab5.common.models.*;

import java.io.File;
import java.time.LocalDateTime;
import java.util.Scanner;

public class CsvLoader {
    private final String fileName;
    private final IOManager ioManager;
    private final CollectionManager collectionManager;

    public CsvLoader(CollectionManager collectionManager, IOManager ioManager) throws EnvironmentVariableNotSetException{
    this.fileName = System.getenv("COLLECTION_FILE");
    this.collectionManager =collectionManager;
    this.ioManager = ioManager;

    if(fileName == null || fileName.isEmpty()) {
        throw new EnvironmentVariableNotSetException("Не задана переменная окружения");
        }
    }


    public void loadFromFile() {
        File file = new File(fileName);

        if (!file.exists() || !file.canRead()) {
            ioManager.println("Ошибка: файл не найден или недоступен для чтения");
            return;
        }

        try(Scanner scanner= new Scanner(file)) {

            if (!scanner.hasNextLine()) return;
            scanner.nextLine();

            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                String[] tokens = line.split(",", -1);

                if (tokens.length < 12) {
                    ioManager.println("Пропущена строка с некорректным форматом: " + line);
                    continue;
                }

                try {
                    long id = Long.parseLong(tokens[0]);
                    String name = tokens[1];
                    int x = Integer.parseInt(tokens[2]);
                    float y = Float.parseFloat(tokens[3]);
                    LocalDateTime creationDate = LocalDateTime.parse(tokens[4]);
                    Boolean realHero = Boolean.parseBoolean(tokens[5]);
                    boolean hasToothpick = Boolean.parseBoolean(tokens[6]);
                    double impactSpeed = Double.parseDouble(tokens[7]);
                    String soundtrackName = tokens[8];
                    double minutesOfWaiting = Double.parseDouble(tokens[9]);
                    Mood mood = tokens[10].isEmpty() ? null : Mood.valueOf(tokens[10]);
                    Car car = new Car(tokens[11].isEmpty() ? null : Boolean.parseBoolean(tokens[11]));

                    HumanBeing human = new HumanBeing(
                            id,
                            name,
                            new Coordinates(x, y),
                            creationDate,
                            realHero,
                            hasToothpick,
                            impactSpeed,
                            soundtrackName,
                            minutesOfWaiting,
                            mood,
                            car
                    );

                    collectionManager.addFromCsv(human);

                } catch (Exception e) {
                    ioManager.println("Ошибка при чтении строки: " + line + " (" + e.getMessage() + ")");
                }
            }

            ioManager.println("Коллекция успешно загружена из файла: " + fileName);

        } catch (Exception e) {
            ioManager.println("Ошибка при чтении файла: " + e.getMessage());
        }
    }
}
