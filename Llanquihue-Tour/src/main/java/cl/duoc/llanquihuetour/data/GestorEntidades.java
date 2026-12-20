package cl.duoc.llanquihuetour.data;

import cl.duoc.llanquihuetour.model.*;

import java.io.IOException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class GestorEntidades {

    private final List<Registrable> listaEntidades = new ArrayList<>();

    // CARGAR ENTIDADES DESDE ARCHIVOS TXT
    public void cargarDesdeArchivos() throws IOException {

        listaEntidades.clear();

        LectorArchivos lector = new LectorArchivos();

        // CARGAR CLIENTES
        listaEntidades.addAll(
                lector.obtenerClientes(Path.of("src/main/resources/clientes.txt"))
        );

        // CARGAR EMPLEADOS
        boolean b = listaEntidades.addAll(
                lector.obtenerEmpleados(Path.of("src/main/resources/empleados.txt"))
        );

        // CARGAR GUÍAS TURÍSTICOS
        listaEntidades.addAll(
                lector.obtenerGuias(Path.of("src/main/resources/guiasturisticos.txt"))
        );

        // CARGAR OPERADORES
        listaEntidades.addAll(
                lector.obtenerOperadores(Path.of("src/main/resources/operadores.txt"))
        );

        // CARGAR VEHÍCULOS
        listaEntidades.addAll(
                lector.obtenerVehiculos(Path.of("src/main/resources/vehiculos.txt"))
        );

        // CARGAR RUTAS GASTRONÓMICAS
        listaEntidades.addAll(
                lector.obtenerRutasGastronomicas(
                        Path.of("src/main/resources/rutas_gastronomicas.txt")
                )
        );

        // CARGAR PASEOS LACUSTRES
        listaEntidades.addAll(
                lector.obtenerPaseosLacustres(
                        Path.of("src/main/resources/paseos_lacustres.txt")
                )
        );

        // CARGAR EXCURSIONES CULTURALES
        listaEntidades.addAll(
                lector.obtenerExcursionesCulturales(
                        Path.of("src/main/resources/excursiones_culturales.txt")
                )
        );
    }

    // AGREGAR UNA NUEVA ENTIDAD
    public void agregarEntidad(Registrable entidad) {

        int posicion = listaEntidades.size();

        for (int i = 0; i < listaEntidades.size(); i++) {

            if (listaEntidades.get(i).getClass().equals(entidad.getClass())) {
                posicion = i + 1;
            }
        }

        listaEntidades.add(posicion, entidad);
    }

    // OBTENER LA LISTA DE ENTIDADES
    public List<Registrable> getListaEntidades() {
        return listaEntidades;
    }

    // GENERAR RESUMEN DE LAS ENTIDADES
    public String generarResumen() {

        StringBuilder resumen = new StringBuilder();

        for (Registrable r : listaEntidades) {

            if (r instanceof Empleado) {
                resumen.append("\nEMPLEADO\n");

            } else if (r instanceof Cliente) {
                resumen.append("\nCLIENTE\n");

            } else if (r instanceof GuiaTuristico) {
                resumen.append("\nGUÍA TURÍSTICO\n");

            } else if (r instanceof Operador) {
                resumen.append("\nOPERADOR\n");

            } else if (r instanceof Vehiculo) {
                resumen.append("\nVEHÍCULO\n");

            } else if (r instanceof ServicioTuristico) {
                resumen.append("\nSERVICIO TURÍSTICO\n");
            }

            resumen.append(r.mostrarResumen());
            resumen.append("\n------------------------------\n");
        }

        return resumen.toString();
    }

    // BUSCAR PERSONA POR RUT
    public Persona buscarPorRut(String rut) {

        if (rut == null || rut.isBlank()) {
            throw new IllegalArgumentException("El RUT no puede estar vacío.");
        }

        String rutBuscado = rut.replace(".", "")
                .replace("-", "")
                .replace(" ", "")
                .toUpperCase();

        for (Registrable entidad : listaEntidades) {

            if (entidad instanceof Persona) {

                Persona persona = (Persona) entidad;

                String rutActual = persona.getRut()
                        .replace("-", "")
                        .toUpperCase();

                if (rutActual.equals(rutBuscado)) {
                    return persona;
                }
            }
        }

        return null;
    }

    // FILTRAR ENTIDADES POR TIPO
    public List<Registrable> filtrarPorTipo(Class<?> tipo) {

        List<Registrable> resultado = new ArrayList<>();

        for (Registrable entidad : listaEntidades) {

            if (tipo.isInstance(entidad)) {
                resultado.add(entidad);
            }
        }

        return resultado;
    }

    public List<Registrable> filtrarPorTipo(Class<?> tipo, String texto) {

        List<Registrable> resultado = new ArrayList<>();

        if (texto == null) {
            return resultado;
        }

        for (Registrable entidad : listaEntidades) {
            if (tipo.isInstance(entidad)
                    && entidad.mostrarResumen().toLowerCase().contains(texto.toLowerCase())) {
                resultado.add(entidad);
            }
        }

        return resultado;
    }
}
