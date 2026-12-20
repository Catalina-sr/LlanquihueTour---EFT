package cl.duoc.llanquihuetour.model;

public class PaseoLacustre extends ServicioTuristico{

    private String tipoEmbarcacion;

    public PaseoLacustre(String nombre, int precio, double duracionHoras, String tipoEmbarcacion) {
        super(nombre, precio, duracionHoras);

        setTipoEmbarcacion(tipoEmbarcacion);

    }
    public String getTipoEmbarcacion(){
        return tipoEmbarcacion;
    }

    public void setTipoEmbarcacion(String tipoEmbarcacion){
        if(tipoEmbarcacion == null || tipoEmbarcacion.isBlank()){
            throw new IllegalArgumentException("El campo tipo de embarcación no puede estar vacío.");
        }

        this.tipoEmbarcacion = tipoEmbarcacion.trim();
    }

    @Override
    public String getTipoTour() {
        return "Paseo Lacustre";
    }

    @Override
    public String toString() {
        return super.toString() +
                "\nTipo de Embarcación: " + tipoEmbarcacion;
    }
}
