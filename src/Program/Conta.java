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
}
