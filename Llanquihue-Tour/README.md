# LlanquihueTour — Laboratorio Semana 8

## Autor del proyecto

- **Nombre:** Catalina Soto Repol
- **Asignatura:** Desarrollo Orientado a Objetos I
- **Institución:** Duoc UC

## Cómo acceder y ejecutar el proyecto

**Para revisar el código:**

1. Ingresar al repositorio de GitHub.
2. Abrir las carpetas y archivos para revisar el código fuente directamente desde la plataforma.

**Para ejecutar el proyecto en IntelliJ IDEA:**

1. Descargar el proyecto desde GitHub o clonarlo mediante Git.
2. Si se descarga como archivo ZIP, descomprimirlo en una carpeta del computador.
3. Abrir IntelliJ IDEA y seleccionar **File → Open**.
4. Buscar y seleccionar la carpeta del proyecto.
5. Esperar a que IntelliJ IDEA termine de cargar los archivos.
6. Verificar que el proyecto tenga configurado un JDK compatible con Java 23.
7. Navegar hasta `src/main/java/cl/duoc/llanquihuetour/ui/Main.java`.
8. Abrir `Main.java` y presionar el botón **Run** (triángulo verde) para ejecutar el programa.
9. Se abrirá la ventana principal de Llanquihue Tour, desde donde se podrán registrar y visualizar las distintas entidades.

**Ubicación de la clase principal:**

`src/main/java/cl/duoc/llanquihuetour/ui/Main.java`

## Estructura del proyecto

```text
Llanquihue-Tour/
├── src/
│   └── main/
│       ├── java/
│       │   └── cl/duoc/llanquihuetour/
│       │       ├── data/
│       │       │   ├── GestorEntidades.java
│       │       │   └── LectorArchivos.java
│       │       │
│       │       ├── model/
│       │       │   ├── Registrable.java
│       │       │   ├── Persona.java
│       │       │   ├── Direccion.java
│       │       │   ├── Empleado.java
│       │       │   ├── Cliente.java
│       │       │   ├── GuiaTuristico.java
│       │       │   ├── Operador.java
│       │       │   ├── Vehiculo.java
│       │       │   ├── ServicioTuristico.java
│       │       │   ├── RutaGastronomica.java
│       │       │   ├── PaseoLacustre.java
│       │       │   └── ExcursionCultural.java
│       │       │
│       │       └── ui/
│       │           ├── Main.java
│       │           └── VentanaPrincipal.java
│       │
│       └── resources/
│           ├── clientes.txt
│           ├── empleados.txt
│           ├── guiasturisticos.txt
│           ├── operadores.txt
│           ├── vehiculos.txt
│           ├── rutas_gastronomicas.txt
│           ├── paseos_lacustres.txt
│           └── excursiones_culturales.txt
│
├── pom.xml
└── README.md
```

## Paquetes del proyecto

- **data:** Contiene las clases `GestorEntidades` y `LectorArchivos`. La primera se encarga de administrar la colección de objetos, agregar nuevos registros y generar resúmenes. La segunda permite leer los archivos de texto y cargar la información inicial de las distintas entidades.

- **model:** Contiene las clases que representan las distintas entidades del sistema, sus atributos, relaciones y comportamientos. Incluye las clases `Persona`, `Direccion`, `Cliente`, `Empleado`, `GuiaTuristico`, `Operador`, `Vehiculo`, `ServicioTuristico`, `RutaGastronomica`, `PaseoLacustre` y `ExcursionCultural`. También incorpora la interfaz `Registrable` y la clase abstracta `ServicioTuristico`.

- **ui:** Contiene las clases `Main` y `VentanaPrincipal`. La primera permite iniciar el programa y la segunda implementa la interfaz gráfica mediante Java Swing.

- **resources:** Contiene los ocho archivos de texto utilizados para almacenar los registros iniciales de clientes, empleados, guías turísticos, operadores, vehículos y servicios turísticos.

## Funcionalidades

- Cargar registros iniciales desde ocho archivos de texto.
- Registrar empleados, clientes, guías turísticos y operadores.
- Registrar vehículos y distintos servicios turísticos.
- Seleccionar el tipo de entidad mediante un menú desplegable.
- Actualizar dinámicamente los campos del formulario según la entidad seleccionada.
- Validar que los campos obligatorios estén completos.
- Manejar errores mediante excepciones.
- Almacenar diferentes tipos de objetos en una misma colección.
- Mostrar los registros existentes y las nuevas entidades ingresadas.
- Organizar los nuevos registros según su tipo de entidad.
- Identificar los tipos de entidades mediante `instanceof`.

## Interfaz gráfica

La aplicación cuenta con una ventana principal desarrollada utilizando Java Swing, que permite ingresar información de las distintas entidades del sistema.

Para realizar un registro:

1. Seleccionar el tipo de entidad en el menú desplegable.
2. Completar los campos que aparecen automáticamente según la selección.
3. Presionar el botón **Registrar**.
4. El sistema valida los datos y agrega la nueva entidad a la colección.
5. El registro se muestra junto con las entidades que ya estaban almacenadas.

Los nuevos registros se incorporan al inicio de la colección mediante `add(0, entidad)`.

## Conceptos aplicados

- Programación orientada a objetos.
- Encapsulamiento.
- Herencia.
- Composición.
- Clases abstractas.
- Interfaces.
- Sobrescritura de métodos.
- Polimorfismo.
- Colecciones genéricas mediante `ArrayList` y `List`.
- Uso de `Map` y `LinkedHashMap`.
- Diferenciación de tipos mediante `instanceof`.
- Lectura de archivos mediante `BufferedReader`.
- Manejo de eventos con Java Swing.
- Validación de datos y manejo de excepciones.
- Organización modular mediante paquetes.

## Objetivo académico

El objetivo del proyecto es integrar los contenidos aprendidos durante la asignatura, desarrollando una aplicación en Java que permita gestionar distintas entidades mediante programación orientada a objetos, interfaces, polimorfismo y colecciones genéricas, incorporando además la lectura de archivos de texto y una interfaz gráfica para facilitar el ingreso y visualización de información.