package be.ifapme.todo;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import be.ifapme.todo.database.DatabaseConnection;

public class Main {
    public static void main(String[] args) throws SQLException {
        Connection connection = new DatabaseConnection().todo();

        // Meta data
        // DatabaseMetaData meta = connection.getMetaData();
        // IO.println(meta.getClass().getName());
        // IO.println(meta.getDriverName());
        // IO.println(meta.getJDBCMajorVersion());
        // IO.println(meta.getDatabaseProductName() + " / " +
        // meta.getDatabaseMajorVersion());

        // Select pour compter le nombre de tâches présentes
        // SELECT COUNT(*) AS total FROM task => total: 20;
        Statement statement = connection.createStatement();
        ResultSet beforeCount = statement.executeQuery("SELECT COUNT(*) AS total FROM task");
        beforeCount.next();
        int beforeTotal = beforeCount.getInt("total");
        IO.println("Total de tasks: " + beforeTotal);

        // Mettre à jour la ligne qui porte le nom Lire le déroulé JDBC
        // UPDATE task SET done = TRUE WHERE name = "Lire le déroulé JDBC"
        int updatedRows = statement.executeUpdate("UPDATE task SET done = TRUE WHERE name = 'Lire le déroulé JDBC'");
        IO.println("Nombre de tasks mises à jour: " + updatedRows);

        // Créer une nouvelle task avec le nom "temporaire"
        // INSERT INTO task VALUES ('temporaire', FALSE)
        statement.executeUpdate("INSERT INTO task (name, done) VALUES ('temporaire', FALSE)",
                Statement.RETURN_GENERATED_KEYS);
        ResultSet createdResult = statement.getGeneratedKeys();
        createdResult.next();
        int createdId = createdResult.getInt(1);
        IO.println("ID de la task créée: " + createdId);

        // Supprimer toutes les tâches temporaires
        // DELETE FROM task WHERE name = 'temporaire'
        statement.execute("DELETE FROM task WHERE name = 'temporaire'");
        int deletedCount = statement.getUpdateCount();
        IO.println("Nombre de lignes supprimées: " + deletedCount);

        ResultSet afterCount = statement.executeQuery("SELECT COUNT(*) AS total FROM task");
        afterCount.next();
        int afterTotal = afterCount.getInt("total");
        IO.println("Total de tasks: " + afterTotal);

        // Récupérer le status de la tâche qui contien "la première" info venant de
        // l'extérieur (champ de recherche)
        // SELECT done FROM task WHERE name LIKE '%?%'
        PreparedStatement preparedStatement = connection
                .prepareStatement("SELECT done FROM task WHERE name LIKE ?");
        preparedStatement.setString(1, "%la première%");
        ResultSet searchedTask = preparedStatement.executeQuery();
        searchedTask.next();

        boolean searchTaskIsDone = searchedTask.getBoolean("done");
        IO.println("La taĉhe trouvée est en status: " + searchTaskIsDone);

        // Afficher pour toutes les tâches leur nom
        // SELECT name FROM task
        // Avoir une liste de taches (objet) basée sur la liste des tâches en DB
        ResultSet taskNames = statement.executeQuery("SELECT * FROM task");
        List<Task> tasks = new ArrayList<>();
        while (taskNames.next()) {
            tasks.add(new Task(taskNames.getString("name"), taskNames.getBoolean("done")));
        }
        IO.println("Nombre de tâche de la db: " + tasks.size());
    }
}
