import java.util.*;

public class Task8 {
    public static void main(String[] args) {
        Set<Integer> A = new HashSet<>(Arrays.asList(1,2,3));
        Set<Integer> B = new HashSet<>(Arrays.asList(1,2));

        if (A.containsAll(B)) {
            System.out.println("A contains all elements of B");
        }
    }
}
