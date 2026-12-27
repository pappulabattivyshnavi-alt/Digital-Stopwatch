import java.util.Scanner;

public class DigitalStopwatch {
    public static void main(String[] args)
            throws InterruptedException {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter seconds: ");
        int seconds = sc.nextInt();

        for (int i = 1; i <= seconds; i++) {
            Thread.sleep(1000);
            System.out.println("Time: " + i + " seconds");
        }

        System.out.println("Stopwatch completed!");
        sc.close();
    }
}
