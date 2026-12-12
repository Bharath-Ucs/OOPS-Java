import java.util.LinkedList;
import java.util.Scanner;

public class BusRouteManagement {
    public static void main(String[] args) {
        LinkedList<String> route = new LinkedList<>();
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n--- Bus Route Management System ---");
            System.out.println("1. Add Stop at Beginning");
            System.out.println("2. Add Stop at End");
            System.out.println("3. Add Stop at Specific Position");
            System.out.println("4. Remove Stop by Name");
            System.out.println("5. Remove Stop by Position");
            System.out.println("6. Search for a Bus Stop");
            System.out.println("7. Display Route");
            System.out.println("8. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine(); // Consume newline

            switch (choice) {
                case 1:
                    System.out.print("Enter bus stop name: ");
                    String firstStop = sc.nextLine();
                    route.addFirst(firstStop);
                    System.out.println("Bus stop '" + firstStop + "' added at the beginning.");
                    break;

                case 2:
                    System.out.print("Enter bus stop name: ");
                    String lastStop = sc.nextLine();
                    route.addLast(lastStop);
                    System.out.println("Bus stop '" + lastStop + "' added at the end.");
                    break;

                case 3:
                    System.out.print("Enter bus stop name: ");
                    String posStop = sc.nextLine();
                    System.out.print("Enter position (1 to " + (route.size() + 1) + "): ");
                    int addPos = sc.nextInt();
                    sc.nextLine();

                    if (addPos >= 1 && addPos <= route.size() + 1) {
                        route.add(addPos - 1, posStop);
                        System.out.println("Bus stop '" + posStop + "' added at position " + addPos + ".");
                    } else {
                        System.out.println("Invalid position!");
                    }
                    break;

                case 4:
                    System.out.print("Enter bus stop name to remove: ");
                    String removeName = sc.nextLine();
                    if (route.remove(removeName)) {
                        System.out.println("Bus stop '" + removeName + "' removed successfully.");
                    } else {
                        System.out.println("Bus stop '" + removeName + "' not found in the route.");
                    }
                    break;

                case 5:
                    System.out.print("Enter position to remove (1 to " + route.size() + "): ");
                    int remPos = sc.nextInt();
                    sc.nextLine();

                    if (remPos >= 1 && remPos <= route.size()) {
                        String removed = route.remove(remPos - 1);
                        System.out.println("Bus stop '" + removed + "' at position " + remPos + " removed.");
                    } else {
                        System.out.println("Invalid position! Bus stop not found.");
                    }
                    break;

                case 6:
                    System.out.print("Enter bus stop name to search: ");
                    String searchStop = sc.nextLine();
                    int index = route.indexOf(searchStop);
                    if (index != -1) {
                        System.out.println("Bus stop '" + searchStop + "' found at position " + (index + 1) + ".");
                    } else {
                        System.out.println("Bus stop '" + searchStop + "' not found in the route.");
                    }
                    break;

                case 7:
                    if (route.isEmpty()) {
                        System.out.println("The bus route is currently empty.");
                    } else {
                        System.out.println("Bus Route Order: " + String.join(" -> ", route));
                    }
                    break;

                case 8:
                    System.out.println("Exiting Bus Route Management System.");
                    break;

                default:
                    System.out.println("Invalid choice! Please try again.");
            }
        } while (choice != 8);

        sc.close();
        System.out.println("Bharath U\n1WN52CS051");
    }
}
