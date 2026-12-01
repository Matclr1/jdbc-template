package be.ifapme.todo;

public class Task {
    private String name;
    private boolean done;

    public Task(String name, boolean done) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name cannot be empty.");
        }

        this.name = name;
        this.done = done;
    }

    public String getName() {
        return this.name;
    }

    public boolean getDone() {
        return this.done;
    }
}
