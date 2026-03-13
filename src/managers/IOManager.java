package managers;

import models.*;
import java.io.FileNotFoundException;
import java.util.HashSet;
import java.util.Scanner;
import java.io.File;
import java.util.Set;

/**
 * Класс управляющий вводом
 */
public class IOManager {

    private Scanner scanner = new Scanner(System.in);
    private boolean scriptMode = false;
    private final Set<String> executingScripts = new HashSet<>();

    public IOManager(){}

    public void print(String message){
        System.out.print(message);
    }

    public void println(String message){
        System.out.println(message);
    }
    public void println(Object obj){
        System.out.println(obj);
    }

    public void printError(String message){
        System.out.println(message);
    }

    public String readLine() {
        if(!scanner.hasNextLine()){
            if(scriptMode){
                scanner = new Scanner(System.in);
                scriptMode = false;
                println("Переход в интерактивный режим");
            }
            else{
                return null;
            }
        }
        return scanner.nextLine().trim();
    }

    /**
     * Метод для исполнения скрипта с командами
     */
    
    public void executeScript(String fileName){

        if(executingScripts.contains(fileName)){
            println("Ошибка: рекурсивный вызов скрипта запрещён.");
            return;
        }

        try{
            scanner.close();
            scanner = new Scanner(new File(fileName));
            scriptMode = true;
            executingScripts.add(fileName);
            println("Выполнение скрипта: " + fileName);
        } catch (FileNotFoundException e) {
            println("Файл не найден " + fileName);
        }
    }

    public boolean isScriptMode(){
        return scriptMode;
    }
}
