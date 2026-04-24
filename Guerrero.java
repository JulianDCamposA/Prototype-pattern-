public class Guerrero extends Personaje {

    public Guerrero(String nombre) {
        super(nombre, "Guerrero", 1, 150, 50);
    }

    public Guerrero(Guerrero g) {
        super(g);
    }

    @Override
    public Personaje clone() {
        return new Guerrero(this);
    }
}
