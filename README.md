[README_plantilla_EFT.md](https://github.com/user-attachments/files/35307658/README_plantilla_EFT.md)
![Duoc UC](https://www.duoc.cl/wp-content/uploads/2022/09/logo-0.png)
# 🧠 Evaluación Sumativa 3 – Desarrollo Orientado a Objetos I

## 👤 Autor del proyecto
- **Nombre completo:** Javiera Vidal
- **Sección:** 1
- **Carrera:** Analista Programador Computacional
- **Sede:** Online

---

## 📘 Descripción general del sistema
LlanquihueTourApp es una aplicación en Java (con Maven y Apache POI) que gestiona clientes y empleados de una empresa de turismo, cargando sus datos desde una planilla Excel (personas.xlsx).

Usa herencia: las clases Cliente y Empleado extienden de Persona, y la clase GestorClienteEmpleado clasifica a cada registro según su "Tipo de Usuario" y lo guarda en la lista correspondiente.

Desde consola permite listar todos los registros, mostrar clientes y empleados por separado, y buscar personas por género.

---

## 🧱 Estructura general del proyecto

LlanquihueTourApp_v2/
│
├── personas.xlsx                          ← Datos de entrada (3 clientes, 3 empleados)
├── pom.xml                                ← Maven: Java 21, Apache POI 5.4.1
├── README.md                              ← Documentación del proyecto
│
└── src/main/java/cl/duocuc/llanquihuetourapp/
    │
    ├── model/
    │   ├── Registrable.java               ← Interfaz: declara mostrarResumen()
    │   ├── Persona.java                   ← Superclase base con 10 atributos personales
    │   ├── Cliente.java                   ← extends Persona, implements Registrable
    │   ├── Empleado.java                  ← extends Persona, implements Registrable
    │   ├── GuiaTuristico.java             ← extends Persona, implements Registrable
    │   ├── ColaboradorExterno.java        ← extends Persona, implements Registrable
    │   └── Vehiculo.java                  ← implements Registrable (no es Persona)
    │
    ├── data/
    │   ├── GestorClienteEmpleado.java     ← Lee personas.xlsx y separa Clientes/Empleados
    │   └── GestorEntidades.java           ← ArrayList<Registrable> + lógica instanceof
    │
    └── ui/
        ├── Main.java                      ← Punto de entrada: carga Excel y lanza la GUI
        └── VentanaPrincipal.java          ← JFrame: formularios de ingreso y visualización


````

---

**Repositorio GitHub:** \[https://github.com/javieravidalv/Llanquihue-Tour]
**Fecha de entrega:** \[14/12/2026]

---

© Duoc UC | Escuela de Informática y Telecomunicaciones | Evaluación Sumativa 2
