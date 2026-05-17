import java.util.Scanner;

public class HotelManagement {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Room Status
        boolean room101 = false;
        boolean room102 = false;

        // Customer Names
        String customer101 = "101";
        String customer102 = "102";

        int choice;

        // FOR LOOP
        for (int i = 1; i <= 100; i++) {

            System.out.println("\n===== HOTEL MANAGEMENT SYSTEM =====");
            System.out.println("1. View Rooms");
            System.out.println("2. Book Room");
            System.out.println("3. Exit");

            System.out.print("Enter Choice: ");
            choice = input.nextInt();

            // VIEW ROOMS
            if (choice == 1) {

                System.out.println("\nRoom 101");

                if (room101 == true) {

                    System.out.println("Status: Booked");
                    System.out.println("Customer: " + customer101);
                }

                else {

                    System.out.println("Status: Available");
                }

                System.out.println("Price: Rs 5000");


                System.out.println("\nRoom 102");

                if (room102 == true) {

                    System.out.println("Status: Booked");
                    System.out.println("Customer: " + customer102);
                }

                else {

                    System.out.println("Status: Available");
                }

                System.out.println("Price: Rs 7000");
            }

            // BOOK ROOM
            else if (choice == 2) {

                System.out.print("Enter Room Number: ");
                int roomNo = input.nextInt();

                input.nextLine();

                System.out.print("Enter Customer Name: ");
                String name = input.nextLine();

                // ROOM 101
                if (roomNo == 101 && room101 == false) {

                    room101 = true;
                    customer101 = name;

                    System.out.println("\nRoom 101 Booked Successfully");
                    System.out.println("Customer Name: " + customer101);
                    System.out.println("Bill = Rs 5000");
                }

                // ROOM 102
                else if (roomNo == 102 && room102 == false) {

                    room102 = true;
                    customer102 = name;

                    System.out.println("\nRoom 102 Booked Successfully");
                    System.out.println("Customer Name: " + customer102);
                    System.out.println("Bill = Rs 7000");
                }

                else {

                    System.out.println("\nRoom Already Booked or Invalid");
                }
            }

            // EXIT
            else if (choice == 3) {

                System.out.println("\nThank You!");
                break;
            }

            else {

                System.out.println("\nInvalid Choice");
            }
        }

        input.close();
    }
}