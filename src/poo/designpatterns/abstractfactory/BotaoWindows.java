package poo.designpatterns.abstractfactory;

public class BotaoWindows implements Botao{

    @Override
    public void renderizar() {
        System.out.println("Botão windows foi renderizado");
    }
}
