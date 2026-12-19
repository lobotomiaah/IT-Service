package database;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.sql.*;
import model.Chamado;

public class Database {
 private static final String URL = "jdbc:sqlite:data/IT_Service.db";

 public static Connection connectar() throws SQLException{
     Connection connection = DriverManager.getConnection(URL);
     try(Statement statement = connection.createStatement()){
         statement.execute("PRAGMA foreign_keys = ON");
         statement.execute("PRAGMA busy_timeout = 5000");
         return connection;
     } catch (SQLException e) {
         connection.close();
         throw e;
     }
 }
 private static void criarTabela(Connection connection) throws SQLException{
         try(Statement statement = connection.createStatement()){
             statement.executeUpdate("""
               CREATE TABLE IF NOT EXISTS chamados(
               id INTEGER PRIMARY KEY AUTOINCREMENT,
               nome TEXT NOT NULL,
               titulo TEXT NOT NULL,
               descricao TEXT NOT NULL,
               prioridade TEXT NOT NULL,
               status TEXT  NOT NULL
               )""");
         }
         }

    public static void inicializador() throws SQLException {
        try {
            Files.createDirectories(Paths.get("data"));
            try (Connection connection = connectar()) {
                criarTabela(connection);
            }
        } catch (IOException | SQLException e) {
            throw new IllegalStateException("Erro ao iniciar o banco de dados", e);
        }
    }
 }


