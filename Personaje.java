public abstract class Personaje implements Prototype<Personaje> {

    protected String nombre;
    protected String clase;
    protected int nivel;
    protected int vida;
    protected int energia;

    public Personaje(String nombre, String clase, int nivel, int vida, int energia) {
        this.nombre = nombre;
        this.clase = clase;
        this.nivel = nivel;
        this.vida = vida;
        this.energia = energia;
    }

    public Personaje(Personaje p) {
        this.nombre = p.nombre;
        this.clase = p.clase;
        this.nivel = p.nivel;
        this.vida = p.vida;
        this.energia = p.energia;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void mostrar() {
        System.out.println("Nombre: " + nombre +
                " | Clase: " + clase +
                " | Nivel: " + nivel +
                " | Vida: " + vida +
                " | Energía: " + energia);
    }

    @Override
    public abstract Personaje clone();
}
