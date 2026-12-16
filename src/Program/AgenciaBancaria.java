package Program;

import java.util.Scanner;
import java.util.ArrayList;

public class AgenciaBancaria {
  static Scanner input = new Scanner(System.in);
  static ArrayList<Conta> contasBancarias;

  static void main(String[] args) {
    contasBancarias = new ArrayList<Conta>();
    operacoes();
  }

  public static void operacoes() {
    System.out.println("------------------------------------------------------");
    System.out.println("--------------Bem vindo a nossa Agência---------------");
    System.out.println("------------------------------------------------------");
    System.out.println("***** Selecione uma operação que deseja realizar *****");
    System.out.println("------------------------------------------------------");
    System.out.println("|   Opção 1 - Criar conta   |");
    System.out.println("|   Opção 2 - Depositar     |");
    System.out.println("|   Opção 3 - Sacar         |");
    System.out.println("|   Opção 4 - Transferir    |");
    System.out.println("|   Opção 5 - Listar        |");
    System.out.println("|   Opção 6 - Sair          |");

    int operacao = input.nextInt();

    switch (operacao) {
      case 1:
        criarConta();
        break;
      case 2:
        depositar();
        break;
      case 3:
        sacar();
        break;
      case 4:
        transferir();
        break;
      case 5:
        listar();
        break;
      case 6:
        System.out.println("Até logo");
        System.exit(0);
      default:
        System.out.println("Opção inválida!");
        operacoes();
        break;
    }
  }
}
