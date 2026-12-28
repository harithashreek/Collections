import java.util.*;
class Student{
public static void main(String[] args){
Scanner sc = new Scanner(System.in);
System.out.println("Enter the number of students: ");
int n=sc.nextInt();
System.out.println("Enter the students name: ");
sc.nextLine();
ArrayList<String> arr=new ArrayList<>();
for(int i=0;i<n;i++){
String a =sc.nextLine();
arr.add(a);
}
System.out.println(arr);
}
}
