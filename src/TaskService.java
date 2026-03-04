import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class TaskService {

    public static List<Task> getBlockedSorted(List<Task> tasks) {
        return tasks.stream()
                .filter(Task::isBlocked)
                .sorted(Comparator
                        .comparingInt(Task::getPriority)
                        .thenComparing(Task::getName))
                .collect(Collectors.toList());
    }

    public void markBlocked(Task task, boolean isBlocked, String blockReason) {
        if (isBlocked && (blockReason == null || blockReason.trim().isEmpty())) {
            throw new IllegalArgumentException("Raison du blocage obligatoire si bloqué");
        }
        task.setBlocked(isBlocked);
        task.setBlockReason(blockReason);
    }

}
