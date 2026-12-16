package Program;

import Utilitarios.Utils;

public class Conta {

  private static int counterAccount = 1;
  private int numeroConta;
  private Pessoa pessoa;
  private Double saldo = 0.0;

  // CONSTRUTOR
  public Conta(Pessoa pessoa) {
    this.numeroConta = counterAccount;
    this.pessoa = pessoa;
    counterAccount += 1;
  }

  // GETTERS E SETTERS
  public int getCounterAccount() {
    return numeroConta;
  }

  public void setCounterAccount(int numeroConta) {
    this.numeroConta = numeroConta;
  }

  public Pessoa getPessoa() {
    return pessoa;
  }

  public void setPessoa(Pessoa pessoa) {
    this.pessoa = pessoa;
  }

  public Double getSaldo() {
    return saldo;
  }

  public void setSaldo(Double saldo) {
    this.saldo = saldo;
  }

  public String toString() {
    return "\nNúmero da conta : " + this.getCounterAccount() +
        "\nNome: " + this.pessoa.getNome() +
        "\nCPF: " + this.pessoa.getCPF() +
        "\nEmail: " + this.pessoa.getEmail() +
        "\nSaldo: " + Utils.doubleToString(this.getSaldo()) +
        "\n";
  }

  // MÉTODOS
  public void depositar(Double valor) {
    if (valor > 0) {
      setSaldo(getSaldo() + valor);
      System.out.println("Deposito realizado com sucesso!");
    } else {
      System.out.println("Não é possivel realizar este deposito!");
    }
  }

  public void sacar(Double valor) {
    if (valor > 0 && this.getSaldo() >= valor) {
        setSaldo(getSaldo() - valor);
        System.out.println("Saque no valor de " + valor + " realiado com sucesso!");
    } else {
        System.out.println("Não foi possivel realizar o saque, motivo: Saldo insuficiente");
    }
  }

  public void transferir(Conta contaParaDeposito, Double valor) {
    if (valor > 0 && this.getSaldo() >= valor) {
        setSaldo(getSaldo() - valor);

        contaParaDeposito.saldo = contaParaDeposito.getSaldo() + valor;
        System.out.println("Transferência realizada com sucesso!");
    } else {
        System.out.println("Não foi possível realizar a transferência: Saldo insuficiente!");
    }
  }
}
