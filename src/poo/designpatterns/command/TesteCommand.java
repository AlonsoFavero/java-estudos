package poo.designpatterns.command;

import poo.solid.revisao.projeto_final.Desconto;

public class TesteCommand {
    public static void main(String[] args){

        Luz luz = new Luz();
        LigarLuz ligarLuz = new LigarLuz(luz);
        DesligarLuz desligarLuz = new DesligarLuz(luz);
        ControleRemoto controleRemoto = new ControleRemoto();

        controleRemoto.setComando(ligarLuz);
        controleRemoto.pressionarBotao();
        controleRemoto.setComando(desligarLuz);
        controleRemoto.pressionarBotao();
    }
}
