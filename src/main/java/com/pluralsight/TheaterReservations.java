package com.pluralsight;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class TheaterReservations {

    static void main() {
        Scanner scanner = new Scanner(System.in);
        DateTimeFormatter formatter;

        //Asks user's name
        System.out.println("Please enter your name: ");
        String userName = scanner.nextLine();

        //Asks date they will be coming (MM/dd/yyyy)
        System.out.println("What date will you be coming (MM/dd/yyyy)");
        String reservedDate = scanner.nextLine();
        formatter = DateTimeFormatter.ofPattern("MM/dd/yyyy");
        LocalDate reservationDate = LocalDate.parse(reservedDate, formatter);

        //How many tickets
        System.out.println("How many ticket(s) would you like? ");
        int numberOfTickets = scanner.nextInt();
            //if only one, ticket will be in the output instead of tickets

        //display output
        if (numberOfTickets > 1) {
            System.out.printf("%s tickets reserved for %s under %s", numberOfTickets, reservationDate, userName);
        }
        System.out.printf("%s ticket reserved for %s under %s", numberOfTickets, reservationDate, userName);
    }
}
