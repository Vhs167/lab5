package managers;

import java.io.FileNotFoundException;
import java.util.HashSet;
import java.util.Scanner;
import java.io.File;
import java.util.Set;

/**
 * Класс управляющий вводом
 */
public class InputManager {

    private Scanner scanner = new Scanner(System.in);
    private boolean scriptMode = false;
    private final Set<String> executingScripts = new HashSet<>();

    public String readLine() {
        if(!scanner.hasNextLine()){
            if(scriptMode){
                scanner = new Scanner(System.in);
                scriptMode = false;
                System.out.println("Переход в интерактивный режим");
            }
            else{
                return null;
            }
        }
        return scanner.nextLine().trim();
    }

    /**
     * Метод для исполнения скрипта с командами
     * @param fileName
     */
    public void executeScript(String fileName){

        if(executingScripts.contains(fileName)){
            System.out.println("Ошибка: рекурсивный вызов скрипта запрещён.");
            return;
        }

        try{
            scanner = new Scanner(new File(fileName));
            scriptMode = true;
            executingScripts.add(fileName);
            System.out.println("Выполнение скрипта: " + fileName);
        } catch (FileNotFoundException e) {
            System.out.println("Файл не найден " + fileName);
        }
    }

    public boolean isScriptMode(){
        return scriptMode;
    }
}
