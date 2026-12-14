package poo.designpatterns.facade;

public class CompraFacade {

    Estoque estoque = new Estoque();
    Pagamento pagamento = new Pagamento();
    Entrega entrega = new Entrega();

    public void finalizarCompra(String produto, double valor){

        if (estoque.verificarDisponibilidade(produto)) {
            if (pagamento.processarPagamento(valor)){

                entrega.organizarEntrega(produto);
                System.out.println("Compra finalizada com sucesso!");
            }
        }
    }
}
