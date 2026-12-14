# LlanquihueTourApp v2

Sistema orientado a objetos para la gestión de entidades de la agencia de turismo **Llanquihue Tour**.  
Desarrollado en Java 21 con Maven, integra interfaces, polimorfismo, colecciones genéricas y una interfaz gráfica con Swing.

---

## Descripción del sistema

El sistema permite:
- Cargar clientes y empleados desde un archivo Excel (`personas.xlsx`) usando Apache POI.
- Registrar nuevas entidades (Guía Turístico, Vehículo, Colaborador Externo) desde una GUI.
- Gestionar todas las entidades en una colección polimórfica (`ArrayList<Registrable>`).
- Diferenciar el tipo de cada objeto en tiempo de ejecución con `instanceof`.
- Visualizar un resumen de todos los registros en la interfaz gráfica.

---

## Estructura de paquetes

```
src/main/java/cl/duocuc/llanquihuetourapp/
│
├── model/
│   ├── Registrable.java          ← Interfaz con mostrarResumen()
│   ├── Persona.java              ← Superclase base con atributos personales
│   ├── Cliente.java              ← extends Persona, implements Registrable
│   ├── Empleado.java             ← extends Persona, implements Registrable
│   ├── GuiaTuristico.java        ← extends Persona, implements Registrable
│   ├── ColaboradorExterno.java   ← extends Persona, implements Registrable
│   └── Vehiculo.java             ← implements Registrable (no es Persona)
│
├── data/
│   ├── GestorClienteEmpleado.java  ← Lee personas.xlsx, separa Clientes y Empleados
│   └── GestorEntidades.java        ← ArrayList<Registrable> + instanceof
│
└── ui/
    ├── Main.java                 ← Punto de entrada: carga Excel y lanza la GUI
    └── VentanaPrincipal.java     ← GUI con JFrame para ingresar y visualizar entidades
```

---

## Clases e interfaces utilizadas

| Elemento | Tipo | Descripción |
|---|---|---|
| `Registrable` | Interfaz | Contrato común: declara `mostrarResumen()` |
| `Persona` | Clase abstracta | Superclase con 10 atributos personales, getters y setters |
| `Cliente` | Subclase | Hereda `Persona`, agrega reserva y actividad |
| `Empleado` | Subclase | Hereda `Persona`, agrega cargo, departamento y salario |
| `GuiaTuristico` | Subclase | Hereda `Persona`, agrega idioma, zona y experiencia |
| `ColaboradorExterno` | Subclase | Hereda `Persona`, agrega empresa, servicio y vigencia |
| `Vehiculo` | Clase | Implementa `Registrable` directamente (no es Persona) |
| `GestorClienteEmpleado` | Clase | Lee el `.xlsx` con Apache POI y clasifica personas |
| `GestorEntidades` | Clase | Colección `ArrayList<Registrable>` con lógica `instanceof` |
| `VentanaPrincipal` | Clase GUI | `JFrame` con formularios y área de visualización |

---

## Cómo ejecutar el programa

### Requisitos
- Java 21 o superior
- Maven 3.8+
- El archivo `personas.xlsx` debe estar en la **raíz del proyecto** (mismo nivel que `pom.xml`)

### Desde la terminal
```bash
# Compilar y empaquetar
mvn package

# Ejecutar
java -jar target/llanqihueapp-1.0.0.jar
```

### Desde IntelliJ IDEA
1. Abrir el proyecto como proyecto Maven.
2. Ejecutar la clase `cl.duocuc.llanquihuetourapp.ui.Main`.

Al iniciar, el programa:
1. Carga los datos del Excel y los imprime en consola.
2. Muestra el resumen polimórfico con `instanceof` en consola.
3. Abre la ventana gráfica donde se pueden registrar nuevas entidades y visualizar todos los registros.
