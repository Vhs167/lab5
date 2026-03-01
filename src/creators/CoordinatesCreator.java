package creators;

import exceptions.InvalidFieldException;
import managers.InputManager;
import models.Coordinates;

/**
 * Класс для создания объекта типа Coordinate
 */

public class CoordinatesCreator {

    private final InputManager inputManager;

    public CoordinatesCreator(InputManager inputManager){
        this.inputManager = inputManager;
    }

    public Coordinates create() throws InvalidFieldException {
        while (true) {
            try {
                System.out.print("Введите координату x (>-213): ");
                String inputX = inputManager.readLine();
                if(inputX == null){
                    throw new InvalidFieldException("Выход из цикла");
                }
                int x = Integer.parseInt(inputX);
                if (x <= -213) {
                    System.out.println("x должен быть больше -213. Попробуйте снова.");
                    continue;
                }

                System.out.print("Введите координату y: ");
                String inputY = inputManager.readLine();
                if(inputY == null){
                    throw new InvalidFieldException("Выход из цикла");
                }
                float y = Float.parseFloat(inputY);

                return new Coordinates(x, y);
            }catch(NumberFormatException e){
                System.out.println("Координаты должны быть числами. Попробуйте снова: ");
            }
        }
    }

}
