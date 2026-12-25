package hexlet.code;

public class DiffEntry {

    public enum Status {
        UNCHANGED,
        ADDED,
        REMOVED,
        CHANGED
    }

    private final String key;
    private final Status status;
    private final Object oldValue;
    private final Object newValue;

    public DiffEntry(String key, Status status, Object oldValue, Object newValue) {
        this.key = key;
        this.status = status;
        this.oldValue = oldValue;
        this.newValue = newValue;
    }

    public String getKey() {
        return key;
    }

    public Status getStatus() {
        return status;
    }

    public Object getOldValue() {
        return oldValue;
    }

    public Object getNewValue() {
        return newValue;
    }
}