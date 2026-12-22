package poo.designpatterns.proxy;

public class DocumentoReal implements Documento{

    @Override
    public void abrir() {
        System.out.println("Documento aberto com sucesso!");
    }
}
