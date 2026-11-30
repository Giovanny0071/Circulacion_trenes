import java.util.List;

public class Estacion {
    private String id;
    private List<Anden> andenes;

    public Estacion(String id, List<Anden> andenes) {
        this.id = id;
        this.andenes = andenes;
    }

    public String getId() {
        return id;
    }

    public List<Anden> getAndenes() {
        return andenes;
    }
}
