public class studentdetail {
    String name;
    int rollnum;
    int mark;

    void displaystudentdetail() {
        System.out.println("STUDENT NAME : " + name);
        System.out.println("ROLL NUMBER : " + rollnum);
        System.out.println("MARK : " + mark);

    }

    public static void main(String[] args) {

        studentdetail c1 = new studentdetail();
        c1.name = "VARSHINI";
        c1.rollnum = 101;
        c1.mark = 100;
        c1.displaystudentdetail();

    }
}
