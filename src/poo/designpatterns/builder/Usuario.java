package poo.designpatterns.builder;

public class Usuario {

    private String nome;
    private String email;
    private int idade;
    private String telefone;
    private String endereco;

    public Usuario(String nome, String email, int idade, String telefone, String endereco) {
        this.nome = nome;
        this.email = email;
        this.idade = idade;
        this.telefone = telefone;
        this.endereco = endereco;
    }

    public String getNome() {
        return nome;
    }

    public String getEmail() {
        return email;
    }

    public int getIdade() {
        return idade;
    }

    public String getTelefone() {
        return telefone;
    }

    public String getEndereco() {
        return endereco;
    }
}
