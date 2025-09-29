//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("The cricketer name: ");
        String batsman = scanner.nextLine();

        System.out.println("Enter the stadium: ");
        String stadium = scanner.nextLine();

        System.out.println("Enter the total runs scored by " + batsman + " at " + stadium + ": ");
        int runsScored = scanner.nextInt();

        CricketRunsScored cricketRunsScored = new CricketRunsScored(batsman, stadium, runsScored);
        cricketRunsScored.printReport();

        scanner.close();
    }
}