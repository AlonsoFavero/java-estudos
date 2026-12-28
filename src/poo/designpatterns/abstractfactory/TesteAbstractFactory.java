package poo.designpatterns.abstractfactory;

public class TesteAbstractFactory {
    public static void main(String[] args){

        WindowsFactory windowsFactory = new WindowsFactory();
        MacOsFactory macOsFactory = new MacOsFactory();

       Botao primeirOBotao = windowsFactory.criarBotao();
       Botao segundoBotao = macOsFactory.criarBotao();

       primeirOBotao.renderizar();
       segundoBotao.renderizar();
    }
}
