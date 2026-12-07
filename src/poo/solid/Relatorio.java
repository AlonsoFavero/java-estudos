package poo.solid;

public class Relatorio {

    private String descricao;

    public Relatorio(String descricao) {
        this.descricao = descricao;
    }

    public String getDescricao() {
        return descricao;
    }

    public void gerarRelatorio() {

        System.out.println("Descricao: " + descricao);

    }
}
