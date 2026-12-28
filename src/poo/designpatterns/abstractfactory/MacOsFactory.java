package poo.designpatterns.abstractfactory;

public class MacOsFactory implements InterfaceFactory{

    @Override
    public Botao criarBotao() {
        return new BotaoMacOS();
    }
}
