import java.util.*;

class StudentMarks {
    public static void main(String[] args) {
        HashMap<Integer, String> students = new HashMap<>();

        students.put(101, "Haritha");
        students.put(102, "Priya");
        students.put(103, "Hema");

        System.out.println(students);

        System.out.println(students.get(101));

        students.put(102, "Divya");

        students.remove(103);

        System.out.println(students);
    }
}
