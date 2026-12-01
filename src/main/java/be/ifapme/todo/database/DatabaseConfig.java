package be.ifapme.todo.database;

public class DatabaseConfig {
    private DatabaseType type;
    private String host;
    private String port;
    private String name;
    private String user;
    private String password;

    public DatabaseConfig(DatabaseType type, String host, String port, String name, String user, String password) {
        if (type == null) {
            throw new IllegalArgumentException("Type cannot be null");
        }

        if (host == null || host.isBlank()) {
            throw new IllegalArgumentException("Host cannot be null");
        }

        if (port == null || port.isBlank()) {
            throw new IllegalArgumentException("port cannot be null");
        }

        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("name cannot be null");
        }

        if (user == null || user.isBlank()) {
            throw new IllegalArgumentException("user cannot be null");
        }

        if (password == null || password.isBlank()) {
            throw new IllegalArgumentException("password cannot be null");
        }

        // new StringNotEmptyValidator(password);

        this.type = type;
        this.host = host;
        this.port = port;
        this.name = name;
        this.user = user;
        this.password = password;
    }

    public String getHost() {
        return this.host;
    }

    public String getPort() {
        return this.port;
    }

    public String getName() {
        return this.name;
    }

    public String getUser() {
        return this.user;
    }

    public String getPassword() {
        return this.password;
    }

    public DatabaseType getType() {
        return this.type;
    }
}
