package lab5.commands;

import lab5.common.dto.CollectionResponse;
import lab5.common.dto.Request;
import lab5.managers.CollectionManager;

/**
 *  Команада "count_by_impact_speed выводит количество элементов с заданным полем impactSpeed
 */

public class CountByImpactSpeed extends AbstractCommand{

    private final CollectionManager collectionManager;

    public CountByImpactSpeed(CollectionManager collectionManager){
        super("count_by_impact_speed impactSpeed","вывести количество элементов, значение поля impactSpeed которых равно заданному");
        this.collectionManager = collectionManager;
    }

    @Override
    public CollectionResponse execute(Request request) {
        if(request.getArgs().length != 1){
            throw new IllegalArgumentException(getName() + " принимает один аргумент");
        }
            double impactSpeed = Double.parseDouble(request.getArgs()[0]);
            return collectionManager.countByImpactSpeed(impactSpeed);
    }
}
