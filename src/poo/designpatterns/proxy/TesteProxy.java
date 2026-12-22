package poo.designpatterns.proxy;

public class TesteProxy {
    public static void main(String[] args){

        DocumentoProxy documentoProxy = new  DocumentoProxy(true);
        DocumentoProxy documentoProxy2 = new DocumentoProxy(false);


        documentoProxy.abrir();
        documentoProxy2.abrir();
    }
}
