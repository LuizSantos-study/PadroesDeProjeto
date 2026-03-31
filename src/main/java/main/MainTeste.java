package main;

import model.Contribuicao;
import model.SingletonImpostometro;
import java.util.Scanner;

public class MainTeste {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        //Instância única
        SingletonImpostometro imposto = SingletonImpostometro.getInstancia();

        System.out.println("SISTEMA DE IMPOSTO");

        for (int i = 1; i <= 2; i++) {

            System.out.println("\nUsuário " + i);

            System.out.print("Digite o nome: ");
            String nome = scanner.nextLine();

            System.out.print("Digite o valor pago: ");
            double valor = scanner.nextDouble();
            scanner.nextLine(); // limpa buffer

            imposto.adicionarContribuicao(nome, valor);
        }

        //Contribuições
        System.out.println("\nCONTRIBUIÇÕES REGISTRADAS");
        for (Contribuicao c : imposto.getContribuicoes()) {
            System.out.println("Nome: " + c.getNome() +
                               " | Valor: R$ " + c.getValor());
        }

        //Total acumulado
        System.out.println("\nTOTAL ARRECADADO: R$ " + imposto.getTotal());

        scanner.close();
    }
}
