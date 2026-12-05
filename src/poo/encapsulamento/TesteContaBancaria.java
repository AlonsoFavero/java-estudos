package poo.encapsulamento;

public class TesteContaBancaria {

    public static void main(String[] args) {

        ContaBancaria conta = new ContaBancaria();

        conta.depositar(100);
        conta.depositar(-50);

        System.out.println(conta.consultarSaldo());
    }
}