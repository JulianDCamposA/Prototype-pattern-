public class Mago extends Personaje {

    public Mago(String nombre) {
        super(nombre, "Mago", 1, 80, 150);
    }

    public Mago(Mago m) {
        super(m);
    }

    @Override
    public Personaje clone() {
        return new Mago(this);
    }
}
