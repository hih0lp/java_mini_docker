package mini_docker;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.*;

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
            List<String> command = new ArrayList<>();
            command.add("unshare");
            command.add("--uts");

            command.add("--pid");
            command.add("--mount-proc");

            command.add("hostname");
            command.add("custom-hostname");
            
            command.addAll(Arrays.asList(argv));

            ProcessBuilder proccessBuilder = new ProcessBuilder(command);
            
            proccessBuilder.inheritIO(); //направляем поток в дефолтный вывод
            Process process = proccessBuilder.start();

            int exitCode = process.waitFor();
            
        } catch(Exception e){
            System.out.println(e.getMessage());
            return;
        }
    }
}