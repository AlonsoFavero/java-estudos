package poo.designpatterns.adapter;

public class Adaptador implements Tomada{

    CarregadorAntigo carregador;

    public Adaptador(CarregadorAntigo carregador) {
        this.carregador = carregador;
    }

    @Override
    public String conectar() {
      return  carregador.conectarPinoAntigo();

    }
}
