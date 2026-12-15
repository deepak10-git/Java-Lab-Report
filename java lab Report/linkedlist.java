
import java.util.LinkedList;
import java.util.Scanner;

public class linkedlist {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        LinkedList<String> route = new LinkedList<>();

        int choice, position;
        String stop;

        do {
            System.out.println("\n===== BUS ROUTE MANAGEMENT SYSTEM =====");
            System.out.println("1. Add stop at beginning");
            System.out.println("2. Add stop at end");
            System.out.println("3. Add stop at specified position");
            System.out.println("4. Remove stop by name");
            System.out.println("5. Remove stop by position");
            System.out.println("6. Search for a stop");
            System.out.println("7. Display complete route");
            System.out.println("8. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter bus stop name: ");
                    stop = sc.nextLine();

                    route.addFirst(stop);
                    System.out.println("Stop added at beginning successfully!");
                    break;

                case 2:
                    System.out.print("Enter bus stop name: ");
                    stop = sc.nextLine();

                    route.addLast(stop);
                    System.out.println("Stop added at end successfully!");
                    break;

                case 3:
                    System.out.print("Enter bus stop name: ");
                    stop = sc.nextLine();

                    System.out.print("Enter position: ");
                    position = sc.nextInt();

                    if (position >= 1 && position <= route.size() + 1) {
                        route.add(position - 1, stop);
                        System.out.println("Stop added successfully!");
                    } else {
                        System.out.println("Invalid position!");
                    }
                    break;

                case 4:
                    System.out.print("Enter stop name to remove: ");
                    stop = sc.nextLine();

                    if (route.remove(stop)) {
                        System.out.println("Stop deleted successfully!");
                    } else {
                        System.out.println("Bus stop not found!");
                    }
                    break;

                case 5:
                    System.out.print("Enter position to remove: ");
                    position = sc.nextInt();

                    if (position >= 1 && position <= route.size()) {
                        stop = route.remove(position - 1);
                        System.out.println(stop + " deleted successfully!");
                    } else {
                        System.out.println("Invalid position!");
                    }
                    break;

                case 6:
                    System.out.print("Enter stop name to search: ");
                    stop = sc.nextLine();

                    if (route.contains(stop)) {
                        System.out.println("Bus stop found at position: "
                                + (route.indexOf(stop) + 1));
                    } else {
                        System.out.println("Bus stop not found!");
                    }
                    break;

                case 7:
                    System.out.println("\nComplete Bus Route:");

                    if (route.isEmpty()) {
                        System.out.println("No bus stops available!");
                    } else {
                        for (int i = 0; i < route.size(); i++) {
                            System.out.println((i + 1) + ". " + route.get(i));
                        }
                    }
                    break;

                case 8:
                    System.out.println("Exiting Bus Route Management System.");
                    break;

                default:
                    System.out.println("Invalid choice! Try again.");
            }

        } while (choice != 8);

        sc.close();
    }
}
