package commands;

import dto.CollectionResponse;
import managers.CollectionManager;
import managers.IOManager;

/**
 *  Команада "count_by_impact_speed выводит количество элементов с заданным полем impactSpeed
 */

public class CountByImpactSpeed extends AbstractCommand{

    private final CollectionManager collectionManager;
    private final IOManager ioManager;

    public CountByImpactSpeed(CollectionManager collectionManager, IOManager ioManager){
        super("count_by_impact_speed impactSpeed","вывести количество элементов, значение поля impactSpeed которых равно заданному");
        this.collectionManager = collectionManager;
        this.ioManager = ioManager;
    }

    @Override
    public void execute(String[] args) {
        if(args.length != 1){
            ioManager.println(getName() + " принимает один аргумент");
            return;
        }
        if(collectionManager.isEmpty()){
            ioManager.println("коллекция пуста!");
            return;
        }
        try{
            double impactSpeed = Double.parseDouble(args[0]);
            CollectionResponse response = collectionManager.countByImpactSpeed(impactSpeed);
            ioManager.println(response.getMessage());

        }catch(NumberFormatException e){
            ioManager.println("impactSpeed должен быть числом");
        }

    }
}
