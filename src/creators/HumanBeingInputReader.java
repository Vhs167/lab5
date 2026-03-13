package creators;

import dto.HumanBeingRequest;
import exceptions.InvalidFieldException;
import managers.*;
import models.Mood;

/**
 * Класс для создания объекта типа HumanBeing
 */


public class HumanBeingInputReader {

    private final IOManager ioManager;
    private final CoordinatesInputReader coordinatesInputReader;
    private final CarInputReader carInputReader;

    public HumanBeingInputReader(IOManager ioManager) {
        this.ioManager = ioManager;
        this.coordinatesInputReader = new CoordinatesInputReader(ioManager);
        this.carInputReader = new CarInputReader(ioManager);
    }


    public HumanBeingRequest read() {
        HumanBeingRequest request = new HumanBeingRequest();
        while (true) {
            try {
                request.name = readName();
                request.coordinates = coordinatesInputReader.read();
                request.realHero = readRealHero();
                request.hasToothpick = readHasToothpick();
                request.impactSpeed = readImpactSpeed();
                request.soundtrackName = readSoundtrackName();
                request.minutesOfWaiting = readMinutesOfWaiting();
                request.mood = readMood();
                request.car = carInputReader.read();
                return request;

            } catch (InvalidFieldException e) {
                ioManager.println("Ошибка при создании объекта: " + e.getMessage() + " Попробуйте снова.");
            }
        }
    }

    private String readName() throws InvalidFieldException {
        while (true) {
            ioManager.print("Введите name: ");
            String input = ioManager.readLine();

            if(input ==null){
                throw new InvalidFieldException("Выход из цикла");
            }

            if (input.trim().isEmpty()) {
                ioManager.print("Имя не может быть пустым. Попробуйте снова.");
                continue;
            }

            return input.trim();
        }
    }

    private Boolean readRealHero() throws InvalidFieldException {
        while (true) {
            ioManager.print("Является ли персонаж реальным героем? (true/false): ");
            String input = ioManager.readLine();
            if ("true".equalsIgnoreCase(input)) return true;
            if ("false".equalsIgnoreCase(input)) return false;
            ioManager.print("Введите true или false: ");
            if(input ==null){
                throw new InvalidFieldException("Выход из цикла");
            }
        }
    }

    private boolean readHasToothpick() throws InvalidFieldException {
        while (true) {
            ioManager.print("Есть ли зубочистка? (true/false): ");
            String input = ioManager.readLine();
            if ("true".equalsIgnoreCase(input)) return true;
            if ("false".equalsIgnoreCase(input)) return false;
            ioManager.print("Введите true или false: ");
            if(input == null){
                throw new InvalidFieldException("Выход из цикла");
            }
        }
    }

    private double readImpactSpeed() throws InvalidFieldException {
        while (true) {
            ioManager.print("Введите impactSpeed (double): ");
            String input = ioManager.readLine();
            if(input ==null){
                throw new InvalidFieldException("Выход из цикла");
            }
            try {
                return Double.parseDouble(input);
            } catch (NumberFormatException e) {
                ioManager.print("impactSpeed должен быть числом. Попробуйте снова: ");
            }

        }
    }

    private String readSoundtrackName() throws InvalidFieldException {
        while (true) {
            ioManager.print("Введите soundtrackName: ");
            String input = ioManager.readLine();

            if(input ==null){
                throw new InvalidFieldException("Выход из цикла");
            }

            if (input.trim().isEmpty()) {
                ioManager.print("soundtrackName не может быть пустым. Попробуйте снова: ");
                continue;
            }

            return input.trim();
        }
    }

    private double readMinutesOfWaiting() throws InvalidFieldException {
        while (true) {
            ioManager.print("Введите minutesOfWaiting (double): ");
            String input = ioManager.readLine();
            if(input == null){
                throw new InvalidFieldException("Выход из цикла");
            }
            try {
                return Double.parseDouble(input);
            } catch (NumberFormatException e) {
                ioManager.print("minutesOfWaiting должен быть числом. Попробуйте снова: ");
            }
        }
    }

    private Mood readMood() {
        while (true) {
            ioManager.print("Введите mood (SORROW, LONGING, GLOOM, APATHY, CALM) или оставьте пустым: ");
            String input = ioManager.readLine();
            if (input == null || input.trim().isEmpty()) return null;
            try {
                return Mood.valueOf(input.trim().toUpperCase());
            } catch (IllegalArgumentException e) {
                ioManager.print("Неверное значение mood. Попробуйте снова: ");
            }
        }
    }
}