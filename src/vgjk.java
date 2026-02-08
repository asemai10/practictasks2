import java.util.*;

    class Task2 {
    static boolean isAllowed(String name, HashSet<String> users) {
        return users.contains(name);
    }

    public static void main(String[] args) {
        HashSet<String> users = new HashSet<>();
        users.add("Asemai");
        users.add("Samira");

        System.out.println(isAllowed("Samira", users));
    }
}
