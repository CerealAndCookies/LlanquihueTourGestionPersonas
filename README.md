# Llanquihue Tour: Gestión de Personas

## Autor del proyecto
- **Nombre completo:** Frederico Toranzo
- **Sección:** N/a
- **Carrera:** Analista Programador Computacional
- **Sede:** Campus Online

## Descripción
Sistema básico en Java para gestionar entidades relevantes para las operaciones de Llanquihue Tours, como guías
turísticos, vehículos y colaboradores externos, permitiendo que todas ellas compartan un comportamiento común y puedan
ser gestionadas desde una misma colección. Además, dota al sistema de una interfaz gráfica básica para facilitar la
interacción por parte del personal administrativo.

Contiene características como una interfaz gráfica para mostrar y agregar entidades registrables como distintos
tipos de empleados y vehículos.

Utiliza composición, encapsulamiento, herencia, overriding, polimorfismo, interfaces y manejo de colecciones en archivos
.txt.

## Estructura del proyecto
```
LlanquihueTourGestionPersonas/
├── src/
│   └── main/
│       ├── java/
│       │   ├── app/
│       │   │   └── Main.java                         # Punto de entrada; lanza la interfaz gráfica en Swing
│       │   ├── model/
│       │   │   ├── Registrable.java                  # Interfaz con el contrato común de las entidades
│       │   │   ├── Empleado.java                     # Clase abstracta base para trabajadores
│       │   │   ├── Chofer.java                       # Subclase de Empleado con licencia de conducir
│       │   │   ├── ColaboradorExterno.java           # Subclase de Empleado vinculada a una empresa externa
│       │   │   ├── GuiaTuristico.java                # Subclase de Empleado con tours asignados
│       │   │   └── Vehiculo.java                     # Entidad de flota que implementa Registrable
│       │   ├── service/
│       │   │   └── GestorEntidades.java              # Lee y guarda entidades en archivo .txt usando colecciones
│       │   └── ui/
│       │       ├── GUI.java                          # Ventana principal (JFrame) con listado y botones de acción
│       │       ├── ChoferDialog.java                 # Formulario modal para registrar choferes
│       │       ├── ColaboradorExternoDialog.java     # Formulario modal para registrar colaboradores externos
│       │       ├── GuiaTuristicoDialog.java          # Formulario modal para registrar guías turísticos
│       │       └── VehiculoDialog.java               # Formulario modal para registrar vehículos
│       └── resources/
│           └── entidades.txt                         # Archivo de texto plano con los registros persistidos
├── pom.xml                                           # Configuración del proyecto Maven
└── README.md                                         # Documentación del proyecto
```
## Cómo compilar y ejecutar
1. Clona el repositorio:
   ```
   git clone https://github.com/CerealAndCookies/LlanquihueTourGestionPersonas.git
   ```
2. Abre el proyecto en IntelliJ IDEA.
3. Compílalo con **Build > Build Project**.
4. Abre `src/main/java/app/Main.java` y ejecútalo con **Run**.
5. Interactúa con la ventana principal.

**Repositorio:** https://github.com/CerealAndCookies/LlanquihueTourGestionPersonas