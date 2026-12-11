package labs;
import java.util.*;
public class TaskList {
    private final List<String> tasks = new ArrayList<>();
    public void add(String title) { tasks.add(Objects.requireNonNull(title)); }
    public boolean remove(String title) { return tasks.remove(Objects.requireNonNull(title)); }
    public List<String> all() { return List.copyOf(tasks); }
    public List<String> containing(String text) {
        Objects.requireNonNull(text);
        List<String> result = new ArrayList<>();
        for (String task : tasks) {
            if (task.contains(text)) { result.add(task); }
        }
        return result;
    }
}