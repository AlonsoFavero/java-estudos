package poo.designpatterns.decorator;

public abstract class Adicional implements Cafe{

    private Cafe cafe;

    public Adicional(Cafe cafe) {
        this.cafe = cafe;
    }

    public Cafe getCafe() {
        return cafe;
    }
}
