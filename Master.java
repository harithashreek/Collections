import java.util.*;

class Master.java{
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter 5 integers:");

        ArrayList<Integer> hr = new ArrayList<>();

        for (int i = 0; i < 5; i++) {
            int a = sc.nextInt();
            hr.add(a);
        }

        System.out.println("Original List:");
        System.out.println(hr);

        System.out.println("Enter the number to be removed:");
        int b = sc.nextInt();

        hr.remove(Integer.valueOf(b));

        System.out.println("Updated List:");
        System.out.println(hr);
    }
}
