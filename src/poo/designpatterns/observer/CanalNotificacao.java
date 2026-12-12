package poo.designpatterns.observer;

import java.util.ArrayList;
import java.util.List;

public class CanalNotificacao {

    List<Observador> observadores = new ArrayList();

    public void inscrever(Observador observador){

        observadores.add(observador);
    }

    public void notificar(String mensagem){

      for (Observador observador: observadores){

           observador.atualizar(mensagem);
      }
    }
}
