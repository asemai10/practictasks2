import java.util.*;

    class Task13 {
    public static void main(String[] args) {
        ArrayDeque<Integer> d = new ArrayDeque<>();
        d.addFirst(1);
        d.addLast(2);
        d.addLast(3);

        for (int x : d) {
            System.out.println(x);
        }
    }
}
