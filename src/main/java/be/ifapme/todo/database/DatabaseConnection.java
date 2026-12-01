package be.ifapme.todo.database;

import java.sql.Connection;
import java.sql.SQLException;

public class DatabaseConnection {
    public Connection todo() throws SQLException {
        return new Database(new DatabaseConfig(DatabaseType.MYSQL, "db", "3306", "todo", "student", "student"))
                .connect();
    }
}
