package mini_docker;

import java.util.Arrays;

public class Main {
    public static void main(String[] argv) {
        switch(argv[0]){
            case "run":
                run(Arrays.copyOfRange(argv, 1, argv.length));
        }
    }

    public static void run(String[] argv){
        System.out.println("Запускаю контейнер с PID " + ProcessHandle.current().pid());

        try{
            ProcessBuilder proccessBuilder = new ProcessBuilder(argv);
            
            proccessBuilder.inheritIO(); //направляем поток в вывод

            Process process = proccessBuilder.start();
            
        } catch(Exception e){
            System.out.println(e.getMessage());
            return;
        }
    }
}