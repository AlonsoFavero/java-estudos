package poo.solid.revisao;

public class TesteOCP {
    public static void main(String[] args){

        Circulo circulo = new Circulo(5);
        Retangulo retangulo = new Retangulo(10, 5);

        Forma formaCirculo =  circulo;
        Forma formaRetangulo =  retangulo;

        System.out.println("Área do círculo: " + formaCirculo.calcularArea());
        System.out.println("Área do retângulo: " + formaRetangulo.calcularArea());
        }
    }

