import java.util.*;

public class forback {
    public static void main(String[] args) {
        ArrayList<String> subject = new ArrayList<>();
        subject.add("TAMIL");
        subject.add("ENGLISH");
        subject.add("MATHS");
        subject.add("SCIENCE");
        subject.add("SOCIAL SCIENCE");
        ListIterator<String> itr = subject.listIterator();
        System.out.println("FORWARD DIRECTION : ");
        while (itr.hasNext()) {
            System.out.println(itr.next());
        }
        System.out.println("BACKWARD DIRECTION : ");
        while (itr.hasPrevious()) {
            System.out.println(itr.previous());
        }
    }
}
