package cl.duoc.llanquihuetour.model;

public class ExcursionCultural extends ServicioTuristico{

    private String lugarHistorico;

    public ExcursionCultural(String nombre, int precio, double duracionHoras, String lugarHistorico) {
        super(nombre, precio, duracionHoras);

        setLugarHistorico(lugarHistorico);

    }

    public String getLugarHistorico(){
        return lugarHistorico;
    }

    public void setLugarHistorico(String lugarHistorico){
        if(lugarHistorico == null || lugarHistorico.isBlank()){
            throw new IllegalArgumentException("El campo lugar histórico no puede estar vacío.");
        }

        this.lugarHistorico = lugarHistorico.trim();

    }

    @Override
    public String getTipoTour() {
        return "Excursión Cultural";
    }


    @Override
    public String toString() {
        return super.toString() +
                "\nLugar Histórico: " + lugarHistorico;
    }
}
