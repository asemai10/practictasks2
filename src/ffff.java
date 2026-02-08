import java.util.*;

    class Task4 {
    public static void main(String[] args) {
        HashSet<String> names = new HashSet<>();
        names.add("A");
        names.add("B");
        names.add("C");
        names.add("D");
        names.add("E");

        boolean removed = names.remove("C");
        System.out.println(removed);
        System.out.println(names);
    }
}
