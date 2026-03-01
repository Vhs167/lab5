package commands;

import managers.CollectionManager;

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
    public void execute(String[] args) {
        if(args.length != 1){
            System.out.println(getName() + " принимает один аргумент");
            return;
        }
        if(collectionManager.isEmpty()){
            System.out.println("коллекция пуста!");
            return;
        }
        try{
            double impactSpeed = Double.parseDouble(args[0]);

            int count = collectionManager.countByImpactSpeed(impactSpeed);

            System.out.println("Количество элементов: " + count);
        }catch(NumberFormatException e){
            System.out.println("impactSpeed должен быть числом");
        }

    }
}
