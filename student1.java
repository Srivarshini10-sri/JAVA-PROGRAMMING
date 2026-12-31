import java.util.*;

public class student1 {
    public static void main(String[] args) {
        ArrayList<String> students = new ArrayList<>();
        students.add("AKIL");
        students.add("BOB");
        students.add("CHARLIE");
        students.add("PRIYA");

        Iterator<String> itr = students.iterator();
        while (itr.hasNext()) {
            String name = itr.next();
            if (name.equals("PRIYA")) {
                itr.remove();
            }
        }
        System.out.println("UPDATED STUDENTS LIST : ");
        System.out.println(students);
    }
}
