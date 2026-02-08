import java.util.*;

    class Task9 {
    public static void main(String[] args) {
        String s = "java is java fun";
        String[] words = s.split(" ");

        Set<String> set = new HashSet<>(Arrays.asList(words));
        System.out.println(set);
    }
}
