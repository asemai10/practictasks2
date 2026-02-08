import java.util.*;

    class Task5 {
    public static void main(String[] args) {
        HashSet<Integer> a = new HashSet<>();
        HashSet<Integer> b = new HashSet<>();

        a.add(1);
        b.add(2);
        b.add(3);

        a.addAll(b);
        System.out.println(a);
    }
}
