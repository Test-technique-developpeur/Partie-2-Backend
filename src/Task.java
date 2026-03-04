public class Task {
    private final String name ;
    private final String project ;
    private final int priority ;
    private boolean isBlocked ;
    private String blockReason;

    public Task(String name, String project, int priority, boolean isBlocked, String blockReason) {
        this.name = name;
        this.project = project;
        this.priority = priority;
        this.isBlocked = isBlocked;
        this.blockReason = blockReason;
    }

    public String getName() {
        return name;
    }

    public int getPriority() {
        return priority;
    }

    public boolean isBlocked() {
        return isBlocked;
    }

    public void setBlocked(boolean blocked) {
        isBlocked = blocked;
    }

    public void setBlockReason(String blockReason) {
        this.blockReason = blockReason;
    }

    @Override
    public String toString() {
        return "Task{" +
                "name='" + name + '\'' +
                ", project='" + project + '\'' +
                ", priority=" + priority +
                ", isBlocked=" + isBlocked +
                ", blockReason='" + blockReason + '\'' +
                '}';
    }
}
