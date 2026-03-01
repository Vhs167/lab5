package creators;

import exceptions.InvalidFieldException;
import managers.*;
import models.Car;
import models.Coordinates;
import models.HumanBeing;
import models.Mood;

/**
 * Класс для создания объекта типа HumanBeing
 */


public class HumanBeingCreator {

    private final InputManager inputManager;
    private final CoordinatesCreator coordinatesCreator;
    private final CarCreator carCreator;

    public HumanBeingCreator(InputManager inputManager) {
        this.inputManager = inputManager;
        this.coordinatesCreator = new CoordinatesCreator(inputManager);
        this.carCreator = new CarCreator(inputManager);
    }


    public HumanBeing create() {
        while (true) {
            try {
                String name = readName();
                Coordinates coordinates = coordinatesCreator.create();
                Boolean realHero = readRealHero();
                boolean hasToothpick = readHasToothpick();
                double impactSpeed = readImpactSpeed();
                String soundtrackName = readSoundtrackName();
                double minutesOfWaiting = readMinutesOfWaiting();
                Mood mood = readMood();
                Car car = carCreator.create();

                return new HumanBeing(
                        name,
                        coordinates,
                        realHero,
                        hasToothpick,
                        impactSpeed,
                        soundtrackName,
                        minutesOfWaiting,
                        mood,
                        car
                );
            } catch (InvalidFieldException e) {
                System.out.println("Ошибка при создании объекта: " + e.getMessage() + " Попробуйте снова.");
            }
        }
    }

    private String readName() throws InvalidFieldException {
        while (true) {
            System.out.print("Введите name: ");
            String input = inputManager.readLine();
            if (input.trim().isEmpty()) {
                System.out.print("Имя не может быть пустым. Попробуйте снова.");
                continue;
            }
            if(input ==null){
                throw new InvalidFieldException("Выход из цикла");
            }
            return input.trim();
        }
    }

    private Boolean readRealHero() throws InvalidFieldException {
        while (true) {
            System.out.print("Является ли персонаж реальным героем? (true/false):");
            String input = inputManager.readLine();
            if ("true".equalsIgnoreCase(input)) return true;
            if ("false".equalsIgnoreCase(input)) return false;
            System.out.print("Введите true или false.");
            if(input ==null){
                throw new InvalidFieldException("Выход из цикла");
            }
        }
    }

    private boolean readHasToothpick() throws InvalidFieldException {
        while (true) {
            System.out.print("Есть ли зубочистка? (true/false): ");
            String input = inputManager.readLine();
            if ("true".equalsIgnoreCase(input)) return true;
            if ("false".equalsIgnoreCase(input)) return false;
            System.out.print("Введите true или false: ");
            if(input == null){
                throw new InvalidFieldException("Выход из цикла");
            }
        }
    }

    private double readImpactSpeed() throws InvalidFieldException {
        while (true) {
            System.out.print("Введите impactSpeed (double): ");
            try {
                return Double.parseDouble(inputManager.readLine());
            } catch (NumberFormatException e) {
                System.out.print("impactSpeed должен быть числом. Попробуйте снова: ");
            }
            if(inputManager.readLine() ==null){
                throw new InvalidFieldException("Выход из цикла");
            }
        }
    }

    private String readSoundtrackName() throws InvalidFieldException {
        while (true) {
            System.out.print("Введите soundtrackName: ");
            String input = inputManager.readLine();
            if (input.trim().isEmpty()) {
                System.out.print("soundtrackName не может быть пустым. Попробуйте снова: ");
                continue;
            }
            if(input ==null){
                throw new InvalidFieldException("Выход из цикла");
            }
            return input.trim();
        }
    }

    private double readMinutesOfWaiting() throws InvalidFieldException {
        while (true) {
            System.out.print("Введите minutesOfWaiting (double): ");
            try {
                return Double.parseDouble(inputManager.readLine());
            } catch (NumberFormatException e) {
                System.out.print("minutesOfWaiting должен быть числом. Попробуйте снова: ");
            }
            if(inputManager.readLine() ==null){
                throw new InvalidFieldException("Выход из цикла");
            }
        }
    }

    private Mood readMood() {
        while (true) {
            System.out.print("Введите mood (SORROW, LONGING, GLOOM, APATHY, CALM) или оставьте пустым: ");
            String input = inputManager.readLine();
            if (input == null || input.trim().isEmpty()) return null;
            try {
                return Mood.valueOf(input.trim().toUpperCase());
            } catch (IllegalArgumentException e) {
                System.out.print("Неверное значение mood. Попробуйте снова: ");
            }
        }
    }
}