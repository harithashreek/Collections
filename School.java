import java.util.*;class School {
    public static void main(String[] args) {
        Vector<String> fruits = new Vector<>();

        fruits.add("Apple");
        fruits.add("Mango");
        fruits.add("Orange");

        System.out.println(fruits);

        fruits.add("Banana");
        fruits.remove("Mango");

        System.out.println(fruits);
    }
}
