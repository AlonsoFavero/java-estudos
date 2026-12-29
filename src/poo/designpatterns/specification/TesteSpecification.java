package poo.designpatterns.specification;

public class TesteSpecification {
    public static void main(String[] args){

        Candidato candidato = new Candidato("João", 20);
        IdadeMinima idadeMinima = new IdadeMinima(18);

        System.out.println("resultado do candidato: " + idadeMinima.testar(candidato));

    }
}
