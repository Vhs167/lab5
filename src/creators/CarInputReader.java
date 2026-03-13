package creators;


import managers.IOManager;
import models.Car;

/**
 * Класс для создания объекта типа Car
 */


public class CarInputReader {

    private final IOManager ioManager;

    public CarInputReader(IOManager ioManager){
        this.ioManager = ioManager;
    }

    public Car read() {
        while(true){
            ioManager.print("Является ли автомобиль крутым? (true/false): ");
            String input = ioManager.readLine();

            if(input == null || input.trim().isEmpty()){
                ioManager.println("Car не может быть null");
                continue;
            }
            if(input.equalsIgnoreCase("true")){
                return new Car(true);
            }
            if(input.equalsIgnoreCase("false")){
                return new Car(false);
            }

            ioManager.println("Введите true, false: ");
        }
    }
}
