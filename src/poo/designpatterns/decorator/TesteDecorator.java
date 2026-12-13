package poo.designpatterns.decorator;

public class TesteDecorator {
    public static void main(String[] args){

        CafeSimples cafeSimples = new CafeSimples();
        Cafe cafeComLeite = new Leite(cafeSimples);

        System.out.println(cafeComLeite.getDescricao());
        System.out.println(cafeComLeite.getPreco());
    }
}
