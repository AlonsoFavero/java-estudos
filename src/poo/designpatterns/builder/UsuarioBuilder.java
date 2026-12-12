package poo.designpatterns.builder;

public class UsuarioBuilder {

    private String nome;
    private String email;
    private int idade;
    private String telefone;
    private String endereco;

    public UsuarioBuilder nome(String nome){

        this.nome = nome;
        return this;
    }

    public UsuarioBuilder email(String email){
        this.email = email;
        return this;
    }

    public UsuarioBuilder idade(int idade){
        this.idade = idade;
        return this;
    }

    public UsuarioBuilder telefone(String telefone){
        this.telefone = telefone;
        return this;
    }

    public UsuarioBuilder endereco(String endereco){
        this.endereco = endereco;
        return this;

    }

    public Usuario build() {

        return new Usuario(nome, email, idade, telefone, endereco);
    }
}
