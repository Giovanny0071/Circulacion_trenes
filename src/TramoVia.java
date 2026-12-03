public class TramoVia {
    private  String id;
    private  Estacion extremoA;
    private  Estacion extremoB;
    private  int capacidad;
    private  long tiempoBaseMs;
    private SemaforoFerroviario semaforo;

    private int trenesDentro = 0;
    private Estacion estacionDeEntrada = null;


    public TramoVia(String id, Estacion extremoA, Estacion extremoB, int capacidad, long tiempoBaseMs, SemaforoFerroviario semaforo) {
        this.id = id;
        this.extremoA = extremoA;
        this.extremoB = extremoB;
        this.capacidad = capacidad;
        this.tiempoBaseMs = tiempoBaseMs;
        this.semaforo = semaforo;
    }

    public long getTiempoBaseMs() {
        return tiempoBaseMs;
    }
}
