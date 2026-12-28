package poo.designpatterns.abstractfactory;

public class WindowsFactory implements InterfaceFactory{

    @Override
    public Botao criarBotao() {
        return new BotaoWindows();
    }
}
