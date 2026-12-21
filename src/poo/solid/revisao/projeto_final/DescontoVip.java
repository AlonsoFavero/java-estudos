package poo.solid.revisao.projeto_final;

public class DescontoVip implements Desconto{

    @Override
    public double calcular(double valor) {
        return valor * 0.85;
    }
}
