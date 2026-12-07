package poo.solid;

public class TesteRelatorio {
    public static void main(String[] args) {

        Relatorio relatorio = new Relatorio("Relatório financeiro");
        SalvadorRelatorio salvador = new SalvadorRelatorio();

        relatorio.gerarRelatorio();

        salvador.salvar(relatorio);
    }
}
