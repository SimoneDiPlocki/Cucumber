package taskmanager;

public class Task {

    private final String title;
    private boolean complete;

    public Task(String title) {
        this.title = title;
        this.complete = false;
    }

    public String getTitle() {
        return title;
    }

    public boolean isComplete() {
        return complete;
    }

    public void markComplete() {
        this.complete = true;
    }

    public String getStatus() {
        return complete ? "complete" : "incomplete";
    }

    @Override
    public String toString() {
        return "[" + getStatus() + "] " + title;
    }
}
