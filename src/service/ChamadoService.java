package service;
import model.Chamado;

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

        System.out.println("Chamado criado com sucesso para " + nome + ": " + titulo);
    }

}
