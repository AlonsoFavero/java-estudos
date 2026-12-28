package poo.designpatterns.abstractfactory;

public class BotaoMacOS implements Botao{


    @Override
    public void renderizar() {
        System.out.println("Botão MacOS foi renderizado");
    }
}
