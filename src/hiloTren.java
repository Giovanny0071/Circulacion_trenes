import HELPERS.EstadoTren;
import HELPERS.TipoTren;

import java.util.List;

public class hiloTren extends Thread{
    private int id;
    private TipoTren tipo;
    private String origen;
    private String destino;
    private Double velocidad;
    private List<String> ruta;
    private EstadoTren estado = EstadoTren.PREPARADO;
    private String tramoActual = null;
    private int estacionesVisitadas;
    private long tiempoTotalRecorrido = 0;
}
