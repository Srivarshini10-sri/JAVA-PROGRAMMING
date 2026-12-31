import java.util.fuction.Consumer;

public class lamda {
    public static void main(String[] args) {
        Consumer<String> display = name -> {
            System.out.println("STUDENT NAME : " + name);

        };
        display.accept("VARSHINI");
    }
}
