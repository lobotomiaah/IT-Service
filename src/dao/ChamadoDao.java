package dao;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import database.Database;
import model.Chamado;
import model.Prioridade;
import model.Status;

public class ChamadoDao {
    public static boolean registrarChamado(Chamado chamado) {
        String sql = "INSERT INTO chamados(nome,titulo,descricao,prioridade,status) VALUES (?,?,?,?,?)";
        try (Connection connection = Database.connectar();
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
    public static List<Chamado> listarChamados(){
        String verificarSql = "SELECT * FROM chamados";
        List<Chamado> chamadolista = new ArrayList<>();
        try(Connection connection = Database.connectar();
        PreparedStatement stmt = connection.prepareStatement(verificarSql)){
            try(ResultSet rs = stmt.executeQuery()){
             while (rs.next()){
                 int id =rs.getInt("id");
                 String nome =rs.getString("nome");
                  String titulo = rs.getString("titulo");
                  String descricao = rs.getString("descricao");
                  Prioridade prioridade = Prioridade.valueOf(rs.getString("prioridade"));
                  Status status = Status.valueOf(rs.getString("status"));
                 Chamado consultarChamado = new Chamado (
                         id , nome,titulo,descricao,prioridade
                 );
                 consultarChamado.setStatus(status);
                 chamadolista.add(consultarChamado);
             }
            }
        }catch (SQLException e){
            System.out.println("Erro ao consultar chamado"+ e.getMessage());
        }
        return chamadolista;
    }

}
