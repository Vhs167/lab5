package creators;

import exceptions.InvalidFieldException;
import managers.IOManager;
import models.Coordinates;

/**
 * Класс для создания объекта типа Coordinate
 */

public class CoordinatesInputReader {

    private final IOManager ioManager;

    public CoordinatesInputReader(IOManager ioManager){
        this.ioManager = ioManager;
    }

    public Coordinates read() throws InvalidFieldException {
        while (true) {
            try {
                ioManager.print("Введите координату x (>-213): ");
                String inputX = ioManager.readLine();
                if(inputX == null){
                    throw new InvalidFieldException("Выход из цикла");
                }
                int x = Integer.parseInt(inputX);
                if (x <= -213) {
                    ioManager.print("x должен быть больше -213. Попробуйте снова.");
                    continue;
                }

                ioManager.print("Введите координату y: ");
                String inputY = ioManager.readLine();
                if(inputY == null){
                    throw new InvalidFieldException("Выход из цикла");
                }
                float y = Float.parseFloat(inputY);

                return new Coordinates(x, y);
            }catch(NumberFormatException e){
                ioManager.print("Координаты должны быть числами. Попробуйте снова: ");
            }
        }
    }

}
