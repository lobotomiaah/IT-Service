import dao.ChamadoDao;
import model.Chamado;
import service.ChamadoService;
import database.Database;

import java.sql.SQLException;
import java.util.Scanner;
import java.util.SortedMap;

public class Main {
        public static void main(String[] args){
            try {
                Database.inicializador();
                ChamadoDao.listarChamados();
            }catch (SQLException e){
                System.out.println("Erro ao conectar ao banco"+ e.getMessage());
                return;
            }
            Scanner scanner = new Scanner(System.in);
            int opcao = -1;
            do {
                System.out.println("==============================="+
                        "      IT HELPDESK SYSTEM"+
                        " ================================");
                System.out.println("1.Abrir chamado");
                System.out.println("2.Listar chamados");
                System.out.println("3.Buscar chamado por ID");
                System.out.println("4.Alterar status do chamado");
                System.out.println("5.Encerrar chamado");
                System.out.println("6.Sair");
                System.out.println("Digite a opção: ");
                if(scanner.hasNextInt()){
                    opcao = scanner.nextInt();
                    scanner.nextLine();
                }else{
                    System.out.println("Digite apenas numeros!");
                    scanner.nextLine();
                    continue;
                }
                switch (opcao){
                    case 1 -> {
                        System.out.println("-> Abrindo chamado...");
                        ChamadoService.chamadoCriado();
                    }
                    case 2 -> {
                        System.out.println("-> Listando chamado...");
                        ChamadoService.exibirChamados();
                    }
                    case 3 -> System.out.println("-> Buscando chamado por id...");
                    case 4 -> System.out.println("-> Alterando status do chamado...");
                    case 5 -> System.out.println("-> Encerrando chamado....");
                    case 6 -> System.out.println("-> Saindo.....");
                    default -> System.out.println("Numero não está na lista!");
                }

            } while (opcao != 6);
            scanner.close();
        }
}