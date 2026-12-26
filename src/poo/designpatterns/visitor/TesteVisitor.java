package poo.designpatterns.visitor;

public class TesteVisitor {
    public static void main(String[] args){

        CalculadoraImposto calculadoraImposto = new CalculadoraImposto();
        ProdutoEletronico produtoEletronico = new ProdutoEletronico("Notebook", 3000);
        ProdutoAlimenticio produtoAlimenticio = new ProdutoAlimenticio("Arroz", 30);

        System.out.println("Imposto eletrônico: " + produtoEletronico.aceitar(calculadoraImposto));
        System.out.println("Imposto alimentício: " + produtoAlimenticio.aceitar(calculadoraImposto));
    }
}
