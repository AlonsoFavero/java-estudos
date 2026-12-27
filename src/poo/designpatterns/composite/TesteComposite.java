package poo.designpatterns.composite;

public class TesteComposite {
    public static void main(String[] args){

        Pasta documentos = new Pasta("Documentos");
        Pasta fotos = new Pasta("Fotos");
        Arquivo arquivo = new Arquivo("curriculo.pdf");
        Arquivo arquivo2 = new Arquivo("foto.png");

        fotos.adicionar(arquivo2);
        documentos.adicionar(arquivo);
        documentos.adicionar(fotos);
        documentos.exibir();
    }
}
