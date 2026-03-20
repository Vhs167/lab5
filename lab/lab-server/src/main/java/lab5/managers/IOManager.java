package lab5.managers;

import lab5.common.models.*;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;


/**
 * Класс управляющий вводом
 */
public class IOManager {

    private Scanner scanner = new Scanner(System.in);
    private boolean scriptMode = false;


    public void setInput(String fileName) throws FileNotFoundException{
        if(scriptMode){
            scanner.close();
        }

        scanner = new Scanner(new File(fileName));
        scriptMode = true;
    }

    public void resetInput(){
        if (scriptMode) {
            scanner.close();
        }

        scanner = new Scanner(System.in);
        scriptMode = false;
    }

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
        System.out.println("\u001B[31m" + message + "\u001B[0m");
    }

    public String readLine() {
        if(!scanner.hasNextLine()){
            if(scriptMode){
                resetInput();
                println("Переход в интерактивный режим");
            }
            else{
                return null;
            }
        }
        return scanner.nextLine().trim();
    }

    public boolean isScriptMode(){
        return scriptMode;
    }


}
