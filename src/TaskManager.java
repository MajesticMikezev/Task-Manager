import java.util.HashMap;
import java.util.Map;

class TaskManager {

    private final Map<Long, Task> tasks = new HashMap<>();

    public void addTask(Task task) {
        tasks.put(task.getID(), task);
    }

    public Task getTask(long id) {
        return tasks.get(id);
    }

    public boolean removeTask(long id) {
        return tasks.remove(id) != null; 
    }

}