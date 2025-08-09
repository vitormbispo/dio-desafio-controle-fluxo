import exeption.ParametrosInvalidosException;

import java.util.Scanner;

public class Contador {
    public static void main(String[] args) {
        System.out.println("=== Desafio DIO: Contole de fluxo ===");
        Scanner scan = new Scanner(System.in);

        System.out.print("Digite o primeiro número:   ");
        int parametroUm = scan.nextInt();

        System.out.print("Digite o segundo número:   ");
        int parametroDois = scan.nextInt();

        try {
            Contar(parametroUm,parametroDois);
        } catch (ParametrosInvalidosException e) {
            System.out.printf("\nErro: %s",e.getMessage());
        }

    }
    static void Contar(int p1, int p2) throws ParametrosInvalidosException {
        if(p2 < p1) throw new ParametrosInvalidosException("Parâmetros inválidos! O segundo parâmetro deve ser menor ou igual ao primeiro.");

        int contagem = p2 - p1;
        for(int i = 1; i <= contagem;i++) {
            System.out.printf("\nImprimindo número %s",i);
        }
    }
}

