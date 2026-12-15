package Program;

public class Pessoa {

    // CONTADOR PARA ID DE NOVOS CLIENTES
    private static int counter = 1;

    private String nome;
    private String cpf;
    private String email;

    // CONSTRUTOR
    public Pessoa(String nome, String cpf, String email) {
        this.nome = nome;
        this.cpf = cpf;
        this.email = email;
        counter += 1;
    }

    // GETTERS E SETTERS
    public String getNome() {
        return nome;
    }

    public void setNome() {
        this.nome = nome;
    }

    public String getCPF() {
        return cpf;
    }

    public void setCPF() {
        this.cpf = cpf;
    }

    public String getCpf() {
        return email;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail() {
        this.email = email;
    }

    public String toString() {
        return "\nNome: " + this.getNome() +
                "\nCPF: " + this.getCPF() +
                "\nEmail: " + this.getEmail();
    }
}
