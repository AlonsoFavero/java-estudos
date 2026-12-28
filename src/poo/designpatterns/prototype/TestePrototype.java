package poo.designpatterns.prototype;

public class TestePrototype {
    public static void main(String[] args){

        Documento documento = new DocumentoConcreto("Data de nascimentoo", "22-06-2008");

      Documento documento1 =  documento.clonar();


      System.out.println("documento orginal" + documento);
        System.out.println("documento clonado" + documento1);
    }
}
