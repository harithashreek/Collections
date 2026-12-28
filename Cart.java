import java.util.*;

class Cart {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<String> hr = new ArrayList<>();

        System.out.println("Enter 5 products:");

        for (int i = 0; i < 5; i++) {
            String b = sc.nextLine();
            hr.add(b);
        }

        System.out.println("Original Cart: " + hr);

        System.out.println("Enter the product to be added:");
        String c = sc.nextLine();

        hr.add(c);

        System.out.println("Cart after adding the product: " + hr);
    }
}
