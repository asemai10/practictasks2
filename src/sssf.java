import java.util.*;

    class Task15 {
    public static void main(String[] args) {
        ArrayDeque<Integer> d = new ArrayDeque<>();
        d.add(1);
        d.add(2);

        System.out.println(d.peek());
        System.out.println(d.peekFirst());
        System.out.println(d.peekLast());
    }
}
