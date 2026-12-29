
import java.util.*;

class College {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        HashSet<Integer> numbers = new HashSet<>();

        while (true) {

            System.out.println("\n--- SET OPERATIONS ---");
            System.out.println("1. Add Element");
            System.out.println("2. Remove Element");
            System.out.println("3. Search Element");
            System.out.println("4. Display Elements");
            System.out.println("5. Size of Set");
            System.out.println("6. Exit");

            System.out.println("Enter your choice:");
            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.println("Enter number to add:");
                    int a = sc.nextInt();

                    if (numbers.add(a)) {
                        System.out.println("Element added.");
                    } else {
                        System.out.println("Duplicate element!");
                    }
                    break;

                case 2:
                    System.out.println("Enter number to remove:");
                    int b = sc.nextInt();

                    if (numbers.remove(b)) {
                        System.out.println("Element removed.");
                    } else {
                        System.out.println("Element not found.");
                    }
                    break;

                case 3:
                    System.out.println("Enter number to search:");
                    int c = sc.nextInt();

                    if (numbers.contains(c)) {
                        System.out.println("Element found.");
                    } else {
                        System.out.println("Element not found.");
                    }
                    break;

                case 4:
                    System.out.println("Set elements:");
                    System.out.println(numbers);
                    break;

                case 5:
                    System.out.println("Total elements: " + numbers.size());
                    break;

                case 6:
                    System.out.println("Program terminated.");
                    return;

                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
}
