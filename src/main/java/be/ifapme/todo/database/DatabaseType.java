package be.ifapme.todo.database;

public enum DatabaseType {
    MYSQL("mysql"),
    POSTGRES("postgresql");

    DatabaseType(String value) {
        this.value = value;
    }

    private final String value;

    public String getValue() {
        return this.value;
    }
}
