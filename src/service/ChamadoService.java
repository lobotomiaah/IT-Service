package service;
import dao.ChamadoDao;
import database.Database;
import model.Chamado;
import model.Prioridade;
import java.util.List;
import java.util.Scanner;
public class ChamadoService {

    public static void chamadoCriado() {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite o seu nome:");
        String nome = scanner.nextLine();

        System.out.println("Digite o titulo do problema:");
        String titulo = scanner.nextLine();

        System.out.println("Descreva o problema:");
        String descricao = scanner.nextLine();

        System.out.println("Digite a prioridade (BAIXA, MEDIA, ALTA):");
        String prioridadeStr = scanner.nextLine().toUpperCase().trim();

        Prioridade prioridade;
        try {
            prioridade = Prioridade.valueOf(prioridadeStr);
        } catch (IllegalArgumentException e) {
            System.out.println("Prioridade inválida! Definida como BAIXA por padrão.");
            prioridade = Prioridade.BAIXA;
        }

        Chamado novoChamado = new Chamado(0, nome, titulo, descricao, prioridade);

        if (ChamadoDao.registrarChamado(novoChamado)) {
            System.out.println("Chamado registrado no banco com sucesso para " + nome + ": " + titulo);
        } else {
            System.out.println("Falha ao registrar o chamado no banco de dados.");
        }
    }
    public static void exibirChamados(){
        List<Chamado> chamadolistona = ChamadoDao.listarChamados();
        for(Chamado  chamadolistado: chamadolistona){
            System.out.println(chamadolistado);
        }
    }
}
