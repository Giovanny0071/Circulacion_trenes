import HELPERS.EstadoSemaforo;

public class SemaforoFerroviario {
    private  String id;
    private EstadoSemaforo estado;

    public SemaforoFerroviario(String id, EstadoSemaforo estado) {
        this.id = id;
        this.estado = estado;
    }

    public String getId() {
        return id;
    }


    public EstadoSemaforo getEstado() {
        return estado;
    }

    public void setEstado(EstadoSemaforo estado) {
        this.estado = estado;
    }
}
