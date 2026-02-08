import java.util.*;

    class Task21 {
    static ArrayDeque<String> tasks = new ArrayDeque<>();

    static void addTask(String task, boolean highPriority) {
        if (highPriority) tasks.addFirst(task);
        else tasks.addLast(task);
    }

    static void processTask() {
        System.out.println(tasks.pollFirst());
    }

    public static void main(String[] args) {
        addTask("Normal", false);
        addTask("Urgent", true);
        processTask();
    }
}
