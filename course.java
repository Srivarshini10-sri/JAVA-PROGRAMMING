import java.util.*;

public class course {
    public static void main(String[] args) {
        HashSet<String> course = new HashSet<>();
        course.add("JAVA");
        course.add("C");
        course.add("PYTHON");
        course.add("C++");
        System.out.println(course);
        System.out.println(course.size());
        System.out.println(course.contains("PYTHON"));
        System.out.println(course.remove("JAVA"));
        System.out.println(course);
    }
}
