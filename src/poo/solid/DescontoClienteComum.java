package poo.solid;

public class DescontoClienteComum implements Desconto{

    @Override
    public double aplicar(double valor) {
        return valor*0.9;
    }
}
