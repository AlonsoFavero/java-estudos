package poo.solid;

public class TesteDesconto {
   public static void main(String[] args){

        Desconto descontoVip = new DescontoVip();
        Desconto descontoComum = new DescontoClienteComum();

        System.out.println("Cliente comum: " + descontoComum.aplicar(100));
        System.out.println("VIP: " + descontoVip.aplicar(100));
    }
}
