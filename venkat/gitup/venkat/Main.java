import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of passengers: ");
        int n = sc.nextInt();

        int totalAmount = 0;

        for (int i = 1; i <= n; i++) {

            System.out.println("\nPassenger " + i);

            System.out.print("Enter boarding point: ");
            int start = sc.nextInt();

            System.out.print("Enter destination point: ");
            int end = sc.nextInt();

            int fare = (end - start) * 5;
            totalAmount += fare;

            System.out.println("Starting point : " + start);
            System.out.println("Ending point : " + end);
            System.out.println("Ticket Amount : Rs." + fare);
        }

        System.out.println("Total Passengers : " + n);
        System.out.println("Total Collection : Rs." + totalAmount);
    }
}