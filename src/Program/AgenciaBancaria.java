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

  public static void criarConta() {
    System.out.println("\nNome: ");
    String nome = input.next();

    System.out.println("CPF: ");
    String cpf = input.next();

    System.out.println("Email: ");
    String email = input.next();

    Pessoa pessoa = new Pessoa(nome,cpf,email);
    Conta conta = new Conta(pessoa);

    contasBancarias.add(conta);

    System.out.println("Conta criada com sucesso");

    operacoes();
  }

  private static Conta encontrarConta(int numeroConta) {
    Conta conta = null;
    if (!contasBancarias.isEmpty()) {
      for (Conta c: contasBancarias) {
        if (c.getCounterAccount() == numeroConta) {
          conta = c;
        }
      }
    }
    return conta;
  }

  public static void depositar() {
    System.out.println("Número da conta para deposito: ");
    int numeroConta = input.nextInt();

    Conta conta = encontrarConta(numeroConta);

    if (conta != null) {
      System.out.println("Digite o valor de depósito: ");
      Double valorDeposito = input.nextDouble();
      conta.depositar(valorDeposito);
      System.out.println("Depósito realizado com sucesso!");
    } else {
      System.out.println("Conta não encontrada!");
    }

    operacoes();
  }

  public static void sacar() {
    System.out.println("Informe a conta para saque: ");
    int numeroConta = input.nextInt();

    Conta conta = encontrarConta(numeroConta);

    if (conta != null) {
      System.out.println("Informe o valor do saque: ");
      Double valorSaque = input.nextDouble();

      conta.sacar(valorSaque);
    } else {
      System.out.println("Não foi possivel concluir a operação!");
    }

    operacoes();
  }

  public static void transferir() {
    System.out.println("Número conta remetente: ");
    int remetente = input.nextInt();

    Conta contaRemetente = encontrarConta(remetente);

    if (contaRemetente != null) {
      System.out.println("Número conta destinatário: ");
      int destinatario = input.nextInt();

      Conta contaDestinatario = encontrarConta(destinatario);

      if (contaDestinatario != null) {
        System.out.println("Valor da transferência: ");
        Double valorTransferencia = input.nextDouble();

        contaRemetente.transferir(contaDestinatario, valorTransferencia);
      } else {
        System.out.println("Conta não encontrada");
        operacoes();
      }
    } else {
      System.out.println("Conta não encontrada");
      operacoes();
    }

    operacoes();
  }

  public static void listar() {
    if (!contasBancarias.isEmpty()) {
      for (Conta conta: contasBancarias) {
        System.out.println(conta);
      }
    } else {
      System.out.println("Nenhuma conta cadastrada!");
    }
    operacoes();
  }
}
