import java.util.*;

    class Task6 {
    public static void main(String[] args) {
        HashSet<Integer> A = new HashSet<>(Arrays.asList(1,2,3));
        HashSet<Integer> B = new HashSet<>(Arrays.asList(2,3));

        A.removeAll(B);
        System.out.println(A);
    }
}
