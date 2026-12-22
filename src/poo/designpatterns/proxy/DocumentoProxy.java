package poo.designpatterns.proxy;

public class DocumentoProxy implements Documento{

    private DocumentoReal documentoReal;
    private boolean autorizado ;

    public DocumentoProxy(boolean autorizado) {
        this.autorizado = autorizado;
        this.documentoReal = new DocumentoReal();
    }

    @Override
    public void abrir() {
        if(autorizado){

            documentoReal.abrir();
        }else{
            System.out.println("Acesso negado");
        }
    }
}
