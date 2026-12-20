
package cl.duoc.llanquihuetour.ui;

import cl.duoc.llanquihuetour.model.*;
import cl.duoc.llanquihuetour.data.*;

import javax.swing.*;
import java.awt.*;
import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.List;

public class VentanaPrincipal extends JFrame {

    private final GestorEntidades gestor = new GestorEntidades();

    private JComboBox<String> selectorTipo;
    private JComboBox<String> selectorFiltro;
    private JButton botonRegistrar;
    private JButton botonBuscarRut;
    private JTextField campoBuscarRut;
    private JTextField campoTextoFiltro;
    private JPanel panelCampos;
    private JTextArea areaRegistros;
    private Map<String, JTextField> campos = new LinkedHashMap<>();

    private final Color lineColor = new Color(255, 220, 225);

    public VentanaPrincipal() {

        // CARGAR ENTIDADES DESDE ARCHIVOS TXT
        try {
            gestor.cargarDesdeArchivos();

        } catch (IOException e) {

            JOptionPane.showMessageDialog(
                    null,
                    "No se pudieron cargar los archivos: " + e.getMessage(),
                    "Error de carga",
                    JOptionPane.ERROR_MESSAGE
            );

            dispose();
            return;
        }

        setTitle("Llanquihue Tour");
        setSize(1100, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        // PANEL PRINCIPAL
        JPanel panelPrincipal = new JPanel(new BorderLayout(15, 15));
        panelPrincipal.setBackground(lineColor);
        panelPrincipal.setBorder(
                BorderFactory.createEmptyBorder(15, 25, 25, 25)
        );

        // TÍTULO SUPERIOR
        JLabel titulo = new JLabel(
                "Llanquihue Tour",
                SwingConstants.CENTER
        );
        titulo.setFont(new Font("Arial", Font.BOLD, 28));
        panelPrincipal.add(titulo, BorderLayout.NORTH);

        // PANEL IZQUIERDO (FORMULARIO + BOTÓN)
        JPanel panelFormulario = new JPanel(new BorderLayout(10, 10));
        panelFormulario.setBackground(lineColor);
        panelFormulario.setPreferredSize(new Dimension(460, 0));

        // SELECTOR TIPO DE ENTIDAD
        selectorTipo = new JComboBox<>(new String[]{
                "Empleado",
                "Cliente",
                "Guía Turístico",
                "Operador",
                "Vehículo",
                "Ruta Gastronómica",
                "Paseo Lacustre",
                "Excursión Cultural"
        });

        selectorTipo.setBackground(Color.WHITE);
        selectorTipo.addActionListener(e -> actualizarCampos());

        // CONTENEDOR DE CAMPOS DINÁMICOS
        panelCampos = new JPanel();
        panelCampos.setLayout(
                new BoxLayout(panelCampos, BoxLayout.Y_AXIS)
        );
        panelCampos.setBackground(lineColor);
        panelCampos.setBorder(
                BorderFactory.createEmptyBorder(10, 0, 10, 0)
        );

        // BOTÓN REGISTRAR
        botonRegistrar = new JButton("Registrar");
        botonRegistrar.setFont(new Font("Arial", Font.BOLD, 14));
        botonRegistrar.setBackground(Color.WHITE);

        botonRegistrar.addActionListener(e -> registrar());

        // AGREGAR COMPONENTES DEL FORMULARIO
        panelFormulario.add(selectorTipo, BorderLayout.NORTH);
        panelFormulario.add(panelCampos, BorderLayout.CENTER);
        panelFormulario.add(botonRegistrar, BorderLayout.SOUTH);

        // PANEL DERECHO (ÁREA DE REGISTROS)
        areaRegistros = new JTextArea();
        areaRegistros.setEditable(false);
        areaRegistros.setFont(
                new Font("Monospaced", Font.PLAIN, 13)
        );
        areaRegistros.setBorder(
                BorderFactory.createEmptyBorder(10, 10, 10, 10)
        );

        JScrollPane scrollRegistros = new JScrollPane(areaRegistros);
        scrollRegistros.setBorder(
                BorderFactory.createTitledBorder("REGISTROS INGRESADOS")
        );
        scrollRegistros.setBackground(lineColor);

        // PANEL DERECHO (BÚSQUEDA, FILTROS Y REGISTROS)
        JPanel panelDerecho = new JPanel(new BorderLayout(10, 10));
        panelDerecho.setBackground(lineColor);

        // PANEL DE BÚSQUEDA POR RUT
        JPanel panelBusqueda = new JPanel();
        panelBusqueda.setBackground(lineColor);

        campoBuscarRut = new JTextField(15);
        botonBuscarRut = new JButton("Buscar por RUT");

        panelBusqueda.add(new JLabel("RUT:"));
        panelBusqueda.add(campoBuscarRut);
        panelBusqueda.add(botonBuscarRut);

        // PANEL DE FILTROS
        JPanel panelFiltro = new JPanel();
        panelFiltro.setBackground(lineColor);

        selectorFiltro = new JComboBox<>(new String[]{
                "Todos",
                "Empleados",
                "Clientes",
                "Guías Turísticos",
                "Operadores",
                "Vehículos",
                "Rutas Gastronómicas",
                "Paseos Lacustres",
                "Excursiones Culturales"
        });

        JButton botonFiltrar = new JButton("Filtrar");
        JButton botonMostrarTodos = new JButton("Mostrar todos");

        panelFiltro.add(new JLabel("Filtrar por tipo:"));
        panelFiltro.add(selectorFiltro);
        panelFiltro.add(botonFiltrar);
        panelFiltro.add(botonMostrarTodos);

        // PANEL DE BÚSQUEDA POR TEXTO
        JPanel panelBusquedaTexto = new JPanel();
        panelBusquedaTexto.setBackground(lineColor);

        campoTextoFiltro = new JTextField(20);

        panelBusquedaTexto.add(
                new JLabel("Buscar dentro de la categoría:")
        );
        panelBusquedaTexto.add(campoTextoFiltro);

        // CONTENEDOR SUPERIOR
        JPanel panelSuperior = new JPanel(new GridLayout(3, 1, 5, 5));
        panelSuperior.setBackground(lineColor);

        panelSuperior.add(panelBusqueda);
        panelSuperior.add(panelFiltro);
        panelSuperior.add(panelBusquedaTexto);

        panelDerecho.add(panelSuperior, BorderLayout.NORTH);
        panelDerecho.add(scrollRegistros, BorderLayout.CENTER);

        // AGREGAR SECCIONES AL PANEL PRINCIPAL
        panelPrincipal.add(panelFormulario, BorderLayout.WEST);
        panelPrincipal.add(panelDerecho, BorderLayout.CENTER);

        // ACCIONES DE LOS BOTONES
        botonBuscarRut.addActionListener(e -> buscarPorRut());
        botonFiltrar.addActionListener(e -> filtrarRegistros());

        botonMostrarTodos.addActionListener(e -> {
            selectorFiltro.setSelectedItem("Todos");
            campoBuscarRut.setText("");
            campoTextoFiltro.setText("");
            areaRegistros.setText(gestor.generarResumen());
            areaRegistros.setCaretPosition(0);
        });

        // MOSTRAR LOS CAMPOS INICIALES
        actualizarCampos();

        // MOSTRAR LOS REGISTROS INICIALES
        areaRegistros.setText(gestor.generarResumen());
        areaRegistros.setCaretPosition(0);

        add(panelPrincipal);
    }

    // MÉTODO PARA REGISTRAR UNA ENTIDAD
    private void registrar() {

        try {

            // VALIDAR QUE NO EXISTAN CAMPOS VACÍOS
            for (JTextField caja : campos.values()) {
                if (caja.getText().trim().isEmpty()) {
                    mostrarError("Faltan datos.");
                    return;
                }
            }

            // CREAR Y AGREGAR LA ENTIDAD
            Registrable entidad = crearEntidadSegunTipo();
            gestor.agregarEntidad(entidad);

            // LIMPIAR LOS CAMPOS
            limpiarCampos();

            // ACTUALIZAR LOS REGISTROS
            areaRegistros.setText(gestor.generarResumen());
            areaRegistros.setCaretPosition(0);

        } catch (NumberFormatException ex) {
            mostrarError("Revisa los campos numéricos.");

        } catch (DateTimeParseException ex) {
            mostrarError("La fecha debe tener el formato dd-MM-yyyy.");

        } catch (IllegalArgumentException ex) {
            mostrarError(ex.getMessage());
        }
    }

    // MÉTODO PARA CREAR UNA ENTIDAD SEGÚN EL TIPO SELECCIONADO
    private Registrable crearEntidadSegunTipo() {

        DateTimeFormatter formatoChile =
                DateTimeFormatter.ofPattern("dd-MM-yyyy");

        String tipo = (String) selectorTipo.getSelectedItem();

        switch (tipo) {

            case "Empleado":
                return new Empleado(
                        campos.get("Nombre").getText(),
                        LocalDate.parse(
                                campos.get("Fecha de nacimiento").getText().trim(),
                                formatoChile
                        ),
                        campos.get("RUT").getText(),
                        leerDireccion(),
                        Integer.parseInt(campos.get("ID").getText().trim()),
                        campos.get("Cargo").getText()
                );

            case "Cliente":
                return new Cliente(
                        campos.get("Nombre").getText(),
                        LocalDate.parse(
                                campos.get("Fecha de nacimiento").getText().trim(),
                                formatoChile
                        ),
                        campos.get("RUT").getText(),
                        leerDireccion(),
                        campos.get("Teléfono").getText(),
                        campos.get("Correo").getText(),
                        campos.get("Nacionalidad").getText(),
                        campos.get("Contacto de emergencia").getText(),
                        campos.get("Relación contacto").getText()
                );

            case "Guía Turístico":
                return new GuiaTuristico(
                        campos.get("Nombre").getText(),
                        LocalDate.parse(
                                campos.get("Fecha de nacimiento").getText().trim(),
                                formatoChile
                        ),
                        campos.get("RUT").getText(),
                        leerDireccion(),
                        Integer.parseInt(campos.get("ID").getText().trim()),
                        campos.get("Idiomas").getText(),
                        campos.get("Especialidad").getText()
                );

            case "Operador":
                return new Operador(
                        campos.get("Nombre").getText(),
                        LocalDate.parse(
                                campos.get("Fecha de nacimiento").getText().trim(),
                                formatoChile
                        ),
                        campos.get("RUT").getText(),
                        leerDireccion(),
                        Integer.parseInt(campos.get("ID").getText().trim()),
                        campos.get("Empresa").getText(),
                        campos.get("Servicio ofrecido").getText()
                );

            case "Vehículo":
                return new Vehiculo(
                        campos.get("Patente").getText(),
                        campos.get("Marca").getText(),
                        campos.get("Modelo").getText(),
                        Integer.parseInt(campos.get("Capacidad").getText().trim())
                );

            case "Ruta Gastronómica":
                return new RutaGastronomica(
                        campos.get("Nombre").getText(),
                        Integer.parseInt(campos.get("Precio").getText().trim()),
                        Double.parseDouble(campos.get("Duración").getText().trim()),
                        Integer.parseInt(campos.get("Número de paradas").getText().trim())
                );

            case "Paseo Lacustre":
                return new PaseoLacustre(
                        campos.get("Nombre").getText(),
                        Integer.parseInt(campos.get("Precio").getText().trim()),
                        Double.parseDouble(campos.get("Duración").getText().trim()),
                        campos.get("Tipo de embarcación").getText()
                );

            case "Excursión Cultural":
                return new ExcursionCultural(
                        campos.get("Nombre").getText(),
                        Integer.parseInt(campos.get("Precio").getText().trim()),
                        Double.parseDouble(campos.get("Duración").getText().trim()),
                        campos.get("Lugar").getText()
                );

            default:
                throw new IllegalArgumentException(
                        "Selecciona un tipo de entidad válido."
                );
        }
    }

    // MÉTODO PARA LEER LOS DATOS DE LA DIRECCIÓN
    private Direccion leerDireccion() {

        return new Direccion(
                campos.get("Calle").getText(),
                Integer.parseInt(campos.get("Número").getText().trim()),
                campos.get("Comuna").getText(),
                campos.get("Región").getText()
        );
    }

    // MÉTODO PARA LIMPIAR LOS CAMPOS
    private void limpiarCampos() {

        for (JTextField caja : campos.values()) {
            caja.setText("");
        }
    }

    // MÉTODO PARA MOSTRAR MENSAJES DE ERROR
    private void mostrarError(String mensaje) {

        JOptionPane.showMessageDialog(
                this,
                mensaje,
                "Error",
                JOptionPane.ERROR_MESSAGE
        );
    }

    // MÉTODO PARA BUSCAR PERSONA POR RUT
    private void buscarPorRut() {

        String rut = campoBuscarRut.getText().trim();

        if (rut.isEmpty()) {
            mostrarError("Ingresa un RUT para buscar.");
            return;
        }

        Persona persona = gestor.buscarPorRut(rut);

        if (persona == null) {
            areaRegistros.setText(
                    "No se encontró ninguna persona con ese RUT."
            );
        } else {
            areaRegistros.setText(persona.mostrarResumen());
        }

        areaRegistros.setCaretPosition(0);
    }

    // MÉTODO PARA FILTRAR REGISTROS POR TIPO Y TEXTO
    private void filtrarRegistros() {

        String tipo = (String) selectorFiltro.getSelectedItem();
        String textoBuscado = campoTextoFiltro.getText().trim();

        if (tipo.equals("Todos")) {
            areaRegistros.setText(gestor.generarResumen());
            areaRegistros.setCaretPosition(0);
            return;
        }

        Class<?> clase = switch (tipo) {
            case "Empleados" -> Empleado.class;
            case "Clientes" -> Cliente.class;
            case "Guías Turísticos" -> GuiaTuristico.class;
            case "Operadores" -> Operador.class;
            case "Vehículos" -> Vehiculo.class;
            case "Rutas Gastronómicas" -> RutaGastronomica.class;
            case "Paseos Lacustres" -> PaseoLacustre.class;
            case "Excursiones Culturales" -> ExcursionCultural.class;
            default -> null;
        };

        List<Registrable> resultados;

        // SI EL CAMPO ESTÁ VACÍO, FILTRA SOLO POR TIPO
        if (textoBuscado.isEmpty()) {
            resultados = gestor.filtrarPorTipo(clase);

        } else {
            // SI HAY TEXTO, FILTRA POR TIPO Y TEXTO
            resultados = gestor.filtrarPorTipo(clase, textoBuscado);
        }

        StringBuilder texto = new StringBuilder();

        for (Registrable entidad : resultados) {
            texto.append(entidad.mostrarResumen());
            texto.append("\n------------------------------\n");
        }

        if (resultados.isEmpty()) {
            areaRegistros.setText("No se encontraron registros.");
        } else {
            areaRegistros.setText(texto.toString());
        }

        areaRegistros.setCaretPosition(0);
    }

    // MÉTODO PARA AGREGAR CAMPOS AL FORMULARIO
    private void agregarCampo(String nombre) {

        JPanel fila = new JPanel(new BorderLayout(10, 0));
        fila.setBackground(lineColor);
        fila.setBorder(
                BorderFactory.createEmptyBorder(0, 0, 8, 0)
        );
        fila.setMaximumSize(new Dimension(460, 32));

        JLabel etiqueta = new JLabel(nombre + ":");
        etiqueta.setPreferredSize(new Dimension(160, 24));

        JTextField campo = new JTextField();

        fila.add(etiqueta, BorderLayout.WEST);
        fila.add(campo, BorderLayout.CENTER);

        panelCampos.add(fila);
        campos.put(nombre, campo);
    }

    // MÉTODO PARA ACTUALIZAR LOS CAMPOS SEGÚN LA ENTIDAD
    private void actualizarCampos() {

        panelCampos.removeAll();
        campos.clear();

        String tipo = (String) selectorTipo.getSelectedItem();

        switch (tipo) {

            case "Empleado":
                agregarCampo("Nombre");
                agregarCampo("Fecha de nacimiento");
                agregarCampo("RUT");
                agregarCampo("Calle");
                agregarCampo("Número");
                agregarCampo("Comuna");
                agregarCampo("Región");
                agregarCampo("ID");
                agregarCampo("Cargo");
                break;

            case "Cliente":
                agregarCampo("Nombre");
                agregarCampo("Fecha de nacimiento");
                agregarCampo("RUT");
                agregarCampo("Calle");
                agregarCampo("Número");
                agregarCampo("Comuna");
                agregarCampo("Región");
                agregarCampo("Teléfono");
                agregarCampo("Correo");
                agregarCampo("Nacionalidad");
                agregarCampo("Contacto de emergencia");
                agregarCampo("Relación contacto");
                break;

            case "Guía Turístico":
                agregarCampo("Nombre");
                agregarCampo("Fecha de nacimiento");
                agregarCampo("RUT");
                agregarCampo("Calle");
                agregarCampo("Número");
                agregarCampo("Comuna");
                agregarCampo("Región");
                agregarCampo("ID");
                agregarCampo("Idiomas");
                agregarCampo("Especialidad");
                break;

            case "Operador":
                agregarCampo("Nombre");
                agregarCampo("Fecha de nacimiento");
                agregarCampo("RUT");
                agregarCampo("Calle");
                agregarCampo("Número");
                agregarCampo("Comuna");
                agregarCampo("Región");
                agregarCampo("ID");
                agregarCampo("Empresa");
                agregarCampo("Servicio ofrecido");
                break;

            case "Vehículo":
                agregarCampo("Patente");
                agregarCampo("Marca");
                agregarCampo("Modelo");
                agregarCampo("Capacidad");
                break;

            case "Ruta Gastronómica":
                agregarCampo("Nombre");
                agregarCampo("Precio");
                agregarCampo("Duración");
                agregarCampo("Número de paradas");
                break;

            case "Paseo Lacustre":
                agregarCampo("Nombre");
                agregarCampo("Precio");
                agregarCampo("Duración");
                agregarCampo("Tipo de embarcación");
                break;

            case "Excursión Cultural":
                agregarCampo("Nombre");
                agregarCampo("Precio");
                agregarCampo("Duración");
                agregarCampo("Lugar");
                break;
        }

        panelCampos.revalidate();
        panelCampos.repaint();
    }
}
