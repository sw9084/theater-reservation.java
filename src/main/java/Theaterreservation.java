import java.util.Scanner;

public class Theaterreservation {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println(" Please enter your full name:");
        String fullName = scanner.nextLine();
        System.out.println(" please enter the date of the reservation (YYYY-MM-DD):");
        String date = scanner.nextLine();
        System.out.println(" please enter the number of tickets you need");
        int tickets = scanner.nextInt();

        String [] nameParts = fullName.trim().split(" ");
        String formattedName;

        if (nameParts.length >= 2) {
            String firstName = nameParts[0];
            String lastname = nameParts[nameParts.length-1];
            formattedName = lastname + ", " + firstName;
        } else  {
            formattedName = fullName;
        }
        if (tickets == 1) {
            System.out.println(tickets + " ticket have been reserved for " + date + " under " + formattedName);
        } else {
            System.out.println(" tickets reserved has been reserved for " + date + " under " + formattedName);
            scanner.nextLine();
        }

    }
}
