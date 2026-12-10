package poo.solid;

public class BancoDadosPostgreSQL implements BancoDados{

    @Override
    public void salvar(String dados) {
        System.out.println("Salvando no PostgreSQL");
    }
}
