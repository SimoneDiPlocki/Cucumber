package taskmanager;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class TaskManager {

    private final List<Task> tasks = new ArrayList<>();

    public void addTask(String title) {
        tasks.add(new Task(title));
    }

    public void markComplete(String title) {
        tasks.stream()
                .filter(t -> t.getTitle().equals(title))
                .findFirst()
                .ifPresent(Task::markComplete);
    }

    public void removeTask(String title) {
        tasks.removeIf(t -> t.getTitle().equals(title));
    }

    public boolean contains(String title) {
        return tasks.stream().anyMatch(t -> t.getTitle().equals(title));
    }

    public List<Task> getCompleteTasks() {
        return tasks.stream().filter(Task::isComplete).collect(Collectors.toList());
    }

    public List<Task> getIncompleteTasks() {
        return tasks.stream().filter(t -> !t.isComplete()).collect(Collectors.toList());
    }

    public void clear() {
        tasks.clear();
    }

    public void printAll() {
        if (tasks.isEmpty()) {
            System.out.println("Lista zadań jest pusta.");
            return;
        }
        System.out.println("=== Zadania ukończone ===");
        getCompleteTasks().forEach(System.out::println);
        System.out.println("=== Zadania nieukończone ===");
        getIncompleteTasks().forEach(System.out::println);
    }
}
