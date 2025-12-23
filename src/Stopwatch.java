import java.util.Scanner;

public class Stopwatch {
    static long startTime;

    public static void start()
    {
        startTime = System.currentTimeMillis();
        System.out.println("Stopwatch started: ");
    }

    public static long stop()
    {
        long endTime = System.currentTimeMillis();
        System.out.println("Stopwatch stopped...");
        return endTime - startTime;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Press ENTER to start the stopwatch");
        sc.nextLine();
        start();

        System.out.println("Press ENTER to stop the stopwatch");
        sc.nextLine();
        long elapsedTime = stop();

        System.out.println("Elapsed Time: " + (elapsedTime / 1000.0) + " seconds");
    }
}
