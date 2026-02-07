package main;

import dto.Listing;
import service.ListingService;

import java.util.Scanner;

public class MainApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ListingService service = new ListingService();

        while (true) {

            System.out.println("\n--- Airbnb Menu ---");
            System.out.println("1 Add");
            System.out.println("2 View by ID");
            System.out.println("3 View All");
            System.out.println("4 Update");
            System.out.println("5 Delete");
            System.out.println("6 Exit");

            int ch = sc.nextInt();

            switch (ch) {

                case 1:
                    Listing l = new Listing();

                    System.out.print("ID: ");
                    l.setId(sc.nextInt());
                    sc.nextLine();

                    System.out.print("Title: ");
                    l.setTitle(sc.nextLine());

                    System.out.print("Location: ");
                    l.setLocation(sc.nextLine());

                    System.out.print("Price: ");
                    l.setPrice(sc.nextDouble());

                    service.addListing(l);
                    break;

                case 2:
                    System.out.print("Enter ID: ");
                    System.out.println(service.getListing(sc.nextInt()));
                    break;

                case 3:
                    service.getAllListings().forEach(System.out::println);
                    break;

                case 4:
                    Listing u = new Listing();

                    System.out.print("ID: ");
                    u.setId(sc.nextInt());
                    sc.nextLine();

                    System.out.print("Title: ");
                    u.setTitle(sc.nextLine());

                    System.out.print("Location: ");
                    u.setLocation(sc.nextLine());

                    System.out.print("Price: ");
                    u.setPrice(sc.nextDouble());

                    service.updateListing(u);
                    break;

                case 5:
                    System.out.print("Enter ID: ");
                    service.deleteListing(sc.nextInt());
                    break;

                case 6:
                    System.exit(0);
            }
        }
       
        }
}
