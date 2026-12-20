package cl.duoc.llanquihuetour.model;

public class RutaGastronomica extends ServicioTuristico {
    private int numeroParadas;

    public RutaGastronomica(String nombre, int precio, double duracionHoras, int numeroParadas) {
        super(nombre, precio, duracionHoras);

        setNumeroParadas(numeroParadas);
    }

    public int getNumeroParadas() {
        return numeroParadas;
    }

    public void setNumeroParadas(int numeroParadas) {
        if (numeroParadas <= 0) {
            throw new IllegalArgumentException("El número de paradas debe ser mayor a cero.");
        }

        this.numeroParadas = numeroParadas;
    }

    //Sobrescribe el método heredado para indicar el tour correspondiente
    @Override
    public String getTipoTour() {
        return "Ruta Gastronómica";
    }


    @Override
    public String toString() {
        return super.toString() +
                "\nNúmero de Paradas: " + numeroParadas;
    }
}
