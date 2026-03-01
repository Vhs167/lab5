package creators;

import exceptions.InvalidFieldException;
import managers.InputManager;
import models.Car;

/**
 * Класс для создания объекта типа Car
 */


public class CarCreator {

    private final InputManager inputManager;

    public CarCreator(InputManager inputManager){
        this.inputManager = inputManager;
    }

    public Car create() throws InvalidFieldException{
        while(true){
            System.out.print("Является ли автомобиль крутым? (true/false): ");
            String input = inputManager.readLine();

            if(input == null || input.trim().isEmpty()){
                System.out.println("Car не можеи быть null");
                continue;
            }
            if(input.equalsIgnoreCase("true")){
                return new Car(true);
            }
            if(input.equalsIgnoreCase("false")){
                return new Car(false);
            }

            System.out.print("Введите true, false: ");
        }
    }
}
