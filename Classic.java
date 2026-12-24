import java.util.*;
class Classic{
public static void main(String[] args){
ArrayList<String> names=new ArrayList<>();
names.add("Priya");
names.add("Harithra");
names.add("Hema");
names.add("Harshii");
names.add("Haritha");
System.out.println(names);
System.out.println(names.get(2));
names.set(3,"harii");
System.out.println(names);
names.remove(0);
System.out.println(names);
System.out.println(names);
}
}
