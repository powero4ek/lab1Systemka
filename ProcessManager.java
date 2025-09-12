import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

public class ProcessManager {

    public static void main(String[] args) {
        List<Process> processes = new ArrayList<>();
        List<String> processNames = new ArrayList<>();
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));

        for (int i = 0; i < 3; i++) {
            System.out.print("Введите имя процесса для запуска: ");
            try {
                String processName = reader.readLine();
                Process process = new ProcessBuilder(processName).start();
                processes.add(process);
                processNames.add(processName);
                System.out.println("Запущен процесс: " + processName + " (PID: " + process.pid() + ")");
            } catch (IOException e) {
                System.out.println("Не удалось запустить процесс. Проверьте имя.");
                i--;
            }
        }

        try {
            for (int i = 0; i < processes.size(); i++) {
                System.out.print("Завершить процесс '" + processNames.get(i) + "' (д/н)? ");
                String response = reader.readLine();
                if (response.equalsIgnoreCase("д")) {
                    Process process = processes.get(i);
                    if (process.isAlive()) {
                        process.destroy();
                        System.out.println("Процесс '" + processNames.get(i) + "' завершен.");
                    }
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}