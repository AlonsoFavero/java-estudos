package poo.encapsulamento;

public class ContaBancaria {

    private double saldo;

   public void depositar(double valor){

        if(valor > 0){

           saldo += valor ;
        } else {
            System.out.println("Valor de depósito inválido!");
        }
    }

    public double consultarSaldo(){

       return saldo;
    }
}
