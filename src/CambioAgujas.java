import java.util.List;
import java.util.concurrent.Semaphore;

public class CambioAgujas {
    private  String id;
    private List<TramoVia> salidasPosibles;
    private  Semaphore permiso = new Semaphore(1);
    private TramoVia salidaSeleccionada;


    public CambioAgujas(String id, List<TramoVia> salidasPosibles, TramoVia salidaInicial) {
        this.id = id;
        this.salidasPosibles = salidasPosibles;
        this.salidaSeleccionada = salidaInicial;
    }



    



}
