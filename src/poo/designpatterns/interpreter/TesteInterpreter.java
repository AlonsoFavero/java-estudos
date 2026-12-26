package poo.designpatterns.interpreter;

public class TesteInterpreter {
    public static void main(String[] args){

        Numero numero1 = new Numero(10);
        Numero numero = new Numero(5);
        Soma soma = new Soma(numero1, numero);

        System.out.println("Resultado: " + soma.interpretar());
    }
}
