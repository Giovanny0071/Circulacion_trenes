import HELPERS.EstadoTren;
import HELPERS.TipoTren;

import java.util.List;

public class hiloTren extends Thread{
    private int id;
    private TipoTren tipo;
    private Estacion origen;
    private Estacion destino;
    private Double velocidad;
    private List<TramoVia> ruta;
    private EstadoTren estado = EstadoTren.PREPARADO;
    private String tramoActual = null;
    private int estacionesVisitadas = 0;
    private long tiempoTotalRecorrido = 0;

    public hiloTren(int id, TipoTren tipo, Estacion origen, Estacion destino, Double velocidad, List<TramoVia> ruta) {
        this.id = id;
        this.tipo = tipo;
        this.origen = origen;
        this.destino = destino;
        this.velocidad = velocidad;
        this.ruta = ruta;
    }

    public int getIdtren() {
        return id;
    }

    public TipoTren getTipo() {
        return tipo;
    }

    public Estacion getOrigen() {
        return origen;
    }

    public Estacion getDestino() {
        return destino;
    }

    public Double getVelocidad() {
        return velocidad;
    }

    public List<TramoVia> getRuta() {
        return ruta;
    }

    public void setTiempoTotalRecorrido(long tiempoTotalRecorrido) {
        this.tiempoTotalRecorrido = tiempoTotalRecorrido;
    }

    public void setEstacionesVisitadas(int estacionesVisitadas) {
        this.estacionesVisitadas = estacionesVisitadas;
    }

    public void setTramoActual(String tramoActual) {
        this.tramoActual = tramoActual;
    }

    public void setEstado(EstadoTren estado) {
        this.estado = estado;
    }
}
