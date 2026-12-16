package poo.solid.revisao;

public class GeradorRelatorio {

    public String gerar(Relatorio relatorio){

        String titulo = relatorio.getTitulo();
        String conteudo = relatorio.getConteudo();

        String resultado = "RELATÓRIO: " + titulo + "\nConteúdo: " + conteudo;

        return resultado;
    }
}
