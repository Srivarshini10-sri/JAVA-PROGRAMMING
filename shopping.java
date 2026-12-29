import java.util.*;

public class shopping {
    public static void main(String[] args) {
        ArrayList<String> items = new ArrayList<>();
        items.add("kajal");
        items.add("lipstick");
        items.add("mascara");
        items.add("conseler");
        items.add("foundation");
        items.add("compact");

        System.out.println("ITEMS : " + items);
        items.set(2, "eyeshadow");
        System.out.println("ITEMS : " + items);
        items.contains("compact");
        System.out.println("ITEMS : " + items);
        items.remove(4);
        System.out.println("ITEMS : " + items);

    }

}
