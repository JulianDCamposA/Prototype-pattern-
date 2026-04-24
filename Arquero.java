public class Arquero extends Personaje {

    public Arquero(String nombre) {
        super(nombre, "Arquero", 1, 100, 100);
    }

    public Arquero(Arquero a) {
        super(a);
    }

    @Override
    public Personaje clone() {
        return new Arquero(this);
    }
}
