package cl.duoc.llanquihuetour.data;

import cl.duoc.llanquihuetour.model.*;
import java.io.BufferedReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.DateTimeException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.time.format.DateTimeFormatter;


public class LectorArchivos {

    public ArrayList<Cliente> obtenerClientes(Path rutaArchivo)
            throws IOException {

        ArrayList<Cliente> listaClientes = new ArrayList<>();

        try (BufferedReader lector = Files.newBufferedReader(rutaArchivo, StandardCharsets.UTF_8)) {
            String linea;
            int numeroLinea = 0;

            while ((linea = lector.readLine()) != null) {
                numeroLinea++;
                if (linea.isBlank()) {
                    continue;
                }

                String[] campos = linea.split(";", -1);

                if (campos[0].trim().equalsIgnoreCase("Nombre")) {
                    continue;
                }
                if (campos.length != 12) {
                    System.err.println("Se omite linea " + numeroLinea + ": esperábamos 12 campos");
                    continue;
                }

                try {
                    String nombre = campos[0].trim();
                    LocalDate fechaNacimiento = LocalDate.parse(
                            campos[1].trim(), DateTimeFormatter.ofPattern("dd-MM-yyyy")
                    );

                    String rut = campos[2].trim();
                    String calle = campos[3].trim();
                    int numero = Integer.parseInt(campos[4].trim());
                    String comuna = campos[5].trim();
                    String region = campos[6].trim();

                    Direccion direccion = new Direccion(calle, numero, comuna, region);

                    String telefono = campos[7].trim();
                    String correo = campos[8].trim();
                    String nacionalidad = campos[9].trim();
                    String contactoEmergencia = campos[10].trim();
                    String relacionContacto = campos[11].trim();

                    Cliente cliente = new Cliente(
                            nombre,
                            fechaNacimiento,
                            rut,
                            direccion,
                            telefono,
                            correo,
                            nacionalidad,
                            contactoEmergencia,
                            relacionContacto
                    );

                    listaClientes.add(cliente);


                } catch (IllegalArgumentException | DateTimeException e) {
                    System.err.println("Se omite línea " + numeroLinea + ": " + e.getMessage());
                }

            }
        }

        return listaClientes;
    }

    public ArrayList<Empleado> obtenerEmpleados(Path rutaArchivo)
            throws IOException {

        ArrayList<Empleado> listaEmpleados = new ArrayList<>();

        try (BufferedReader lector = Files.newBufferedReader(rutaArchivo, StandardCharsets.UTF_8)) {


            String linea;
            int numeroLinea = 0;

            while ((linea = lector.readLine()) != null) {
                numeroLinea++;
                if (linea.isBlank()) {
                    continue;
                }

                String[] campos = linea.split(";", -1);
                if (campos[0].trim().equalsIgnoreCase("Nombre")) {
                    continue;
                }

                if (campos.length != 9) {
                    System.err.println("Se omite linea " + numeroLinea + ": esperábamos 9 campos");
                    continue;
                }

                try {
                    String nombre = campos[0].trim();
                    LocalDate fechaNacimiento = LocalDate.parse(
                            campos[1].trim(), DateTimeFormatter.ofPattern("dd-MM-yyyy")
                    );

                    String rut = campos[2].trim();
                    String calle = campos[3].trim();
                    int numero = Integer.parseInt(campos[4].trim());
                    String comuna = campos[5].trim();
                    String region = campos[6].trim();

                    int id = Integer.parseInt(campos[7].trim());
                    String cargo = campos[8].trim();

                    Direccion direccion = new Direccion(calle, numero, comuna, region);

                    Empleado empleado = new Empleado(
                            nombre,
                            fechaNacimiento,
                            rut,
                            direccion,
                            id,
                            cargo

                    );

                    listaEmpleados.add(empleado);

                } catch (IllegalArgumentException | DateTimeException e) {
                    System.err.println("Se omite línea " + numeroLinea + ": " + e.getMessage());
                }

            }
        }
        return listaEmpleados;
    }


    public ArrayList<GuiaTuristico> obtenerGuias(Path rutaArchivo)
            throws IOException {

        ArrayList<GuiaTuristico> listaGuias = new ArrayList<>();

        try (BufferedReader lector = Files.newBufferedReader(rutaArchivo, StandardCharsets.UTF_8)) {

            String linea;
            int numeroLinea = 0;

            while ((linea = lector.readLine()) != null) {
                numeroLinea++;
                if (linea.isBlank()) {
                    continue;
                }

                String[] campos = linea.split(";", -1);
                if (campos[0].trim().equalsIgnoreCase("Nombre")) {
                    continue;
                }

                if (campos.length != 10) {
                    System.err.println("Se omite linea " + numeroLinea + ": esperábamos 10 campos");
                    continue;
                }

                try {
                    String nombre = campos[0].trim();

                    LocalDate fechaNacimiento = LocalDate.parse(
                            campos[1].trim(), DateTimeFormatter.ofPattern("dd-MM-yyyy")
                    );

                    String rut = campos[2].trim();
                    String calle = campos[3].trim();
                    int numero = Integer.parseInt(campos[4].trim());
                    String comuna = campos[5].trim();
                    String region = campos[6].trim();

                    int id = Integer.parseInt(campos[7].trim());
                    String idiomas = campos[8].trim();
                    String especialidad = campos[9].trim();

                    Direccion direccion = new Direccion(calle, numero, comuna, region);

                    GuiaTuristico guia = new GuiaTuristico(
                            nombre,
                            fechaNacimiento,
                            rut,
                            direccion,
                            id,
                            idiomas,
                            especialidad
                    );

                    listaGuias.add(guia);


                } catch (IllegalArgumentException | DateTimeException e) {
                    System.err.println("Se omite línea " + numeroLinea + ": " + e.getMessage());
                }
            }
        }

        return listaGuias;
    }

    public ArrayList<Operador> obtenerOperadores(Path rutaArchivo)
            throws IOException {

        ArrayList<Operador> listaOperadores = new ArrayList<>();

        try (BufferedReader lector = Files.newBufferedReader(rutaArchivo, StandardCharsets.UTF_8)) {

            String linea;
            int numeroLinea = 0;

            while ((linea = lector.readLine()) != null) {
                numeroLinea++;

                if (linea.isBlank()) {
                    continue;
                }

                String[] campos = linea.split(";", -1);

                if (campos[0].trim().equalsIgnoreCase("Nombre")) {
                    continue;
                }

                if (campos.length != 10) {
                    System.err.println("Se omite línea " + numeroLinea + ": esperábamos 10 campos");
                    continue;
                }

                try {
                    String nombre = campos[0].trim();

                    LocalDate fechaNacimiento = LocalDate.parse(
                            campos[1].trim(), DateTimeFormatter.ofPattern("dd-MM-yyyy")
                    );

                    String rut = campos[2].trim();
                    String calle = campos[3].trim();
                    int numero = Integer.parseInt(campos[4].trim());
                    String comuna = campos[5].trim();
                    String region = campos[6].trim();

                    int id = Integer.parseInt(campos[7].trim());
                    String empresa = campos[8].trim();
                    String servicioOfrecido = campos[9].trim();

                    Direccion direccion = new Direccion(calle, numero, comuna, region);

                    Operador operador = new Operador(
                            nombre,
                            fechaNacimiento,
                            rut,
                            direccion,
                            id,
                            empresa,
                            servicioOfrecido
                    );

                    listaOperadores.add(operador);

                } catch (IllegalArgumentException | DateTimeException e) {
                    System.err.println("Se omite línea " + numeroLinea + ": " + e.getMessage());
                }
            }
        }

        return listaOperadores;
    }

    public ArrayList<Vehiculo> obtenerVehiculos(Path rutaArchivo)
            throws IOException {

        ArrayList<Vehiculo> listaVehiculos = new ArrayList<>();

        try (BufferedReader lector = Files.newBufferedReader(
                rutaArchivo, StandardCharsets.UTF_8)) {

            String linea;
            int numeroLinea = 0;

            while ((linea = lector.readLine()) != null) {
                numeroLinea++;

                if (linea.isBlank()) {
                    continue;
                }

                String[] campos = linea.split(";", -1);

                if (campos[0].trim().equalsIgnoreCase("Patente")) {
                    continue;
                }

                if (campos.length != 4) {
                    System.err.println("Se omite línea " + numeroLinea
                            + ": esperábamos 4 campos");
                    continue;
                }

                try {
                    String patente = campos[0].trim();
                    String marca = campos[1].trim();
                    String modelo = campos[2].trim();
                    int capacidad = Integer.parseInt(campos[3].trim());

                    Vehiculo vehiculo = new Vehiculo(
                            patente,
                            marca,
                            modelo,
                            capacidad
                    );

                    listaVehiculos.add(vehiculo);

                } catch (IllegalArgumentException e) {
                    System.err.println("Se omite línea " + numeroLinea
                            + ": " + e.getMessage());
                }
            }
        }

        return listaVehiculos;
    }

    public ArrayList<RutaGastronomica> obtenerRutasGastronomicas(Path rutaArchivo)
            throws IOException {

        ArrayList<RutaGastronomica> listaRutas = new ArrayList<>();

        try (BufferedReader lector = Files.newBufferedReader(
                rutaArchivo, StandardCharsets.UTF_8)) {

            String linea;
            int numeroLinea = 0;

            while ((linea = lector.readLine()) != null) {
                numeroLinea++;

                if (linea.isBlank()) {
                    continue;
                }

                String[] campos = linea.split(";", -1);

                if (campos[0].trim().equalsIgnoreCase("Nombre")) {
                    continue;
                }

                if (campos.length != 4) {
                    System.err.println("Se omite línea " + numeroLinea
                            + ": esperábamos 4 campos");
                    continue;
                }

                try {
                    String nombre = campos[0].trim();
                    int precio = Integer.parseInt(campos[1].trim());
                    double duracion = Double.parseDouble(campos[2].trim());
                    int numeroParadas = Integer.parseInt(campos[3].trim());

                    RutaGastronomica ruta = new RutaGastronomica(
                            nombre,
                            precio,
                            duracion,
                            numeroParadas
                    );

                    listaRutas.add(ruta);

                } catch (IllegalArgumentException e) {
                    System.err.println("Se omite línea " + numeroLinea
                            + ": " + e.getMessage());
                }
            }
        }

        return listaRutas;
    }

    public ArrayList<PaseoLacustre> obtenerPaseosLacustres(Path rutaArchivo)
            throws IOException {

        ArrayList<PaseoLacustre> listaPaseos = new ArrayList<>();

        try (BufferedReader lector = Files.newBufferedReader(
                rutaArchivo, StandardCharsets.UTF_8)) {

            String linea;
            int numeroLinea = 0;

            while ((linea = lector.readLine()) != null) {
                numeroLinea++;

                if (linea.isBlank()) {
                    continue;
                }

                String[] campos = linea.split(";", -1);

                if (campos[0].trim().equalsIgnoreCase("Nombre")) {
                    continue;
                }

                if (campos.length != 4) {
                    System.err.println("Se omite línea " + numeroLinea
                            + ": esperábamos 4 campos");
                    continue;
                }

                try {
                    String nombre = campos[0].trim();
                    int precio = Integer.parseInt(campos[1].trim());
                    double duracion = Double.parseDouble(campos[2].trim());
                    String tipoEmbarcacion = campos[3].trim();

                    PaseoLacustre paseo = new PaseoLacustre(
                            nombre,
                            precio,
                            duracion,
                            tipoEmbarcacion
                    );

                    listaPaseos.add(paseo);

                } catch (IllegalArgumentException e) {
                    System.err.println("Se omite línea " + numeroLinea
                            + ": " + e.getMessage());
                }
            }
        }

        return listaPaseos;
    }

    public ArrayList<ExcursionCultural> obtenerExcursionesCulturales(Path rutaArchivo)
            throws IOException {

        ArrayList<ExcursionCultural> listaExcursiones = new ArrayList<>();

        try (BufferedReader lector = Files.newBufferedReader(
                rutaArchivo, StandardCharsets.UTF_8)) {

            String linea;
            int numeroLinea = 0;

            while ((linea = lector.readLine()) != null) {
                numeroLinea++;

                if (linea.isBlank()) {
                    continue;
                }

                String[] campos = linea.split(";", -1);

                if (campos[0].trim().equalsIgnoreCase("Nombre")) {
                    continue;
                }

                if (campos.length != 4) {
                    System.err.println("Se omite línea " + numeroLinea
                            + ": esperábamos 4 campos");
                    continue;
                }

                try {
                    String nombre = campos[0].trim();
                    int precio = Integer.parseInt(campos[1].trim());
                    double duracion = Double.parseDouble(campos[2].trim());
                    String lugar = campos[3].trim();

                    ExcursionCultural excursion = new ExcursionCultural(
                            nombre,
                            precio,
                            duracion,
                            lugar
                    );

                    listaExcursiones.add(excursion);

                } catch (IllegalArgumentException e) {
                    System.err.println("Se omite línea " + numeroLinea
                            + ": " + e.getMessage());
                }
            }
        }

        return listaExcursiones;
    }


}
