public class Main {

    public static void main(String[] args) {

        PrototypeRegistry registry = new PrototypeRegistry();

        registry.addPrototype("guerrero", new Guerrero("Base Guerrero"));
        registry.addPrototype("mago", new Mago("Base Mago"));
        registry.addPrototype("arquero", new Arquero("Base Arquero"));

        Personaje p1 = registry.getPrototype("guerrero");
        p1.setNombre("Aragorn");

        Personaje p2 = registry.getPrototype("mago");
        p2.setNombre(" Merlin ");

        Personaje p3 = registry.getPrototype("arquero");
        p3.setNombre("Artemisa");

        p1.mostrar();
        p2.mostrar();
        p3.mostrar();
    }

}
