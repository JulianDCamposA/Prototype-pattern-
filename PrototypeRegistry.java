import java.util.HashMap;
import java.util.Map;

public class PrototypeRegistry {

    private Map<String, Personaje> prototipos = new HashMap<>();

    public void addPrototype(String key, Personaje personaje) {
        prototipos.put(key, personaje);
    }

    public Personaje getPrototype(String key) {
        return prototipos.get(key).clone();
    }
}
