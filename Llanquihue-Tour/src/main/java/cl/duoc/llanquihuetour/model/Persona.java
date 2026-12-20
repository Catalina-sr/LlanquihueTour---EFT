package cl.duoc.llanquihuetour.model;

import java.time.LocalDate;
import java.time.Period;

public class Persona implements Registrable{
    private String nombre;
    private LocalDate fechaNacimiento;
    private String rut;
    private Direccion direccion;

    public Persona(String nombre, LocalDate fechaNacimiento, String rut, Direccion direccion) {
        setNombre(nombre);
        setFechaNacimiento(fechaNacimiento);
        setRut(rut);
        setDireccion(direccion);
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        if (nombre == null || nombre.isBlank()){
            throw new IllegalArgumentException("El campo nombre no puede estar vacío.");
        }

        this.nombre = nombre.trim();
    }

    public LocalDate getFechaNacimiento() {
        return fechaNacimiento;
    }

    public void setFechaNacimiento(LocalDate fechaNacimiento) {
        // Se valida que la fecha de nacimiento no sea nula.
        if (fechaNacimiento == null || fechaNacimiento.isAfter(LocalDate.now())) {
            throw new IllegalArgumentException("Fecha de nacimiento inválida");
        }

        this.fechaNacimiento = fechaNacimiento;
    }

    public int getEdad(){
        return Period.between(this.fechaNacimiento, LocalDate.now()).getYears();
    }

    public String getRut() {
        return rut;
    }

    public void setRut(String rut) {

        if (rut == null || rut.isBlank()) {
            throw new RutInvalidoException("El RUT no puede estar vacío.");
        }

        // Eliminar puntos, guiones y espacios.
        String rutLimpio = rut.replace(".", "")
                .replace("-", "")
                .replace(" ", "")
                .toUpperCase();

        // Comprobar que tenga un formato válido.
        if (!rutLimpio.matches("\\d{7,8}[0-9K]")) {
            throw new RutInvalidoException("El formato del RUT es inválido.");
        }

        // Separar el cuerpo del RUT y su dígito verificador.
        String cuerpo = rutLimpio.substring(0, rutLimpio.length() - 1);
        char digitoIngresado = rutLimpio.charAt(rutLimpio.length() - 1);

        int suma = 0;
        int multiplicador = 2;

        // Calcular el dígito verificador.
        for (int i = cuerpo.length() - 1; i >= 0; i--) {

            suma += Character.getNumericValue(cuerpo.charAt(i)) * multiplicador;

            multiplicador++;

            if (multiplicador > 7) {
                multiplicador = 2;
            }
        }

        int resto = 11 - (suma % 11);

        char digitoCalculado;

        if (resto == 11) {
            digitoCalculado = '0';
        } else if (resto == 10) {
            digitoCalculado = 'K';
        } else {
            digitoCalculado = (char) ('0' + resto);
        }

        // Comparar el dígito verificador.
        if (digitoIngresado != digitoCalculado) {
            throw new RutInvalidoException("El RUT ingresado no es válido.");
        }

        // Guardar el RUT validado en formato estándar.
        this.rut = cuerpo + "-" + digitoCalculado;
    }

    public Direccion getDireccion() {
        return direccion;
    }

    public void setDireccion(Direccion direccion) {
        //Comprueba que la persona tenga una dirección asignada
        if (direccion == null){
            throw new IllegalArgumentException("El campo dirección no puede estar vacío.");
        }
        this.direccion = direccion;
    }


    @Override
    public String toString() {
        return
                "\nNombre: " + nombre +
                        "\nFecha de Nacimiento: " + fechaNacimiento +
                        "\nEdad: " + getEdad() + " años" +
                        "\nRUT: " + rut +
                        "\nDireccion: " + direccion.getCalle() + " " +
                        direccion.getNumero() + ", " + direccion.getComuna() + ". Región " +
                        direccion.getRegion();


    }

    @Override
    public String mostrarResumen() {
        return toString();
    }



}

