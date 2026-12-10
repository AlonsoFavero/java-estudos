package poo.solid;

public class BancoDadosMySQL implements BancoDados{

    @Override
    public void salvar(String dados) {
        System.out.println("Salvando no MySQL");
    }
}
