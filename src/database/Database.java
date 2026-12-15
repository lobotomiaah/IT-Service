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
    public static boolean registrarChamado(Chamado chamado) {
        String sql = "INSERT INTO chamados(nome,titulo,descricao,prioridade,status) VALUES (?,?,?,?,?)";
        try (Connection connection = connectar();
             PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, chamado.getNomeSolicitante());
            stmt.setString(2, chamado.getTitulo());
            stmt.setString(3, chamado.getDescricao());
            stmt.setString(4, chamado.getPrioridade().name());
            stmt.setString(5, chamado.getStatus().name());
            return stmt.executeUpdate() > 0;
        }catch (SQLException e){
            System.out.println("Erro ao registrar chamado: "+ e.getMessage());
            return false;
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


