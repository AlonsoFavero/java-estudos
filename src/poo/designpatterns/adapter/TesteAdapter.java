package poo.designpatterns.adapter;

public class TesteAdapter {
    public static void main(String[] args){

        CarregadorAntigo carregadorAntigo = new CarregadorAntigo();
        Adaptador adaptador = new Adaptador(carregadorAntigo);
        Tomada tomada = adaptador;

        tomada.conectar();

        System.out.println(tomada.conectar());

    }
}
