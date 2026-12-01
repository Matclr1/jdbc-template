package be.ifapme.todo.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Database {
    private DatabaseConfig config;

    public Database(DatabaseConfig config) {
        if (config == null) {
            throw new IllegalArgumentException("Config cannot be null");
        }

        this.config = config;
    }

    public Connection connect() throws SQLException {
        return DriverManager.getConnection("jdbc:" + this.config.getType().getValue() +"://"+ this.config.getHost() +":"+ this.config.getPort() +"/"+ this.config.getName(), this.config.getUser(), this.config.getPassword());
    }
}
