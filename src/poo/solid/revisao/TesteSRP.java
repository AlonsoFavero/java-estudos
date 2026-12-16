package poo.solid.revisao;

public class TesteSRP {

    public static void main(String[] args){

        Relatorio relatorio = new Relatorio(
                "Vendas",
                "Total de vendas: R$ 5000"
        );

        GeradorRelatorio gerador = new GeradorRelatorio();

        String texto = gerador.gerar(relatorio);

        SalvadorRelatorio salvador = new SalvadorRelatorio();

        salvador.salvar(texto);

        EmailService email = new EmailService();

        email.enviar("destinatario@email.com", texto);
    }
}
