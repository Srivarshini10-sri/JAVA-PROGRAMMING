public class stringbuilder {
    public static void main(String[] args) {
        StringBuilder sb = new StringBuilder("SRI");
        sb.append(" VARSHINI");
        System.out.println(sb);

        sb.insert(2, "III");
        System.out.println(sb);

        sb.delete(0, 2);
        System.out.println(sb);

        sb.replace(0, 2, "SAI");
        System.out.println(sb);

        sb.reverse();
        System.out.println(sb);

        System.out.println(sb.length());
        System.out.println(sb.charAt(2));
        System.out.println(sb.capacity());

        sb.setCharAt(12, 'R');
        System.out.println(sb);

    }
}
