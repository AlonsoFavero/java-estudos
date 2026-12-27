package poo.designpatterns.composite;

import java.util.ArrayList;
import java.util.List;

public class Pasta implements Componente{

    private String nome;

    List<Componente> armazenar = new ArrayList<>();

    public Pasta(String nome) {
        this.nome = nome;
    }

    public void adicionar(Componente componente){

armazenar.add(componente);
    }

    @Override
    public void exibir() {

        for (Componente componente : armazenar) {

            componente.exibir();
        }
    }
}
