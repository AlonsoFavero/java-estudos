package poo.solid;

public class TesteDesconto {
   public static void main(String[] args){

        Desconto descontoVip = new DescontoVip();
        Desconto descontoComum = new DescontoClienteComum();
        CalculadoraDesconto calculadora = new CalculadoraDesconto();

       System.out.println("Calculadora: " + calculadora.calcular( 100, descontoVip));
       System.out.println("Cliente comum: " + calculadora.calcular(100, descontoComum));
        System.out.println("VIP: " + descontoVip.aplicar(100));
    }
}
