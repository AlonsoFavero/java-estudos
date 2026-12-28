package poo.designpatterns.prototype;

public class DocumentoConcreto implements Documento{

    private String titulo;
    private String conteudo;

    public DocumentoConcreto(String titulo, String conteudo) {
        this.titulo = titulo;
        this.conteudo = conteudo;
    }


    public String getTitulo() {
        return titulo;
    }

    public String getConteudo() {
        return conteudo;
    }
    @Override
    public String toString() {
        return "Título: " + titulo + " | Conteúdo: " + conteudo;
    }

    @Override
    public Documento clonar() {
        return new DocumentoConcreto(titulo, conteudo);
    }
}
