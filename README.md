# 📇 Gestor de Contactos — Aplicación Java + MySQL
🧾 Descripción general

Gestor de Contactos es una aplicación de escritorio desarrollada en Java (Swing) que permite administrar una agenda de contactos personales o profesionales.
El proyecto incluye una interfaz gráfica moderna y funcional, conexión a una base de datos MySQL, y operaciones CRUD completas (Crear, Leer, Actualizar y Eliminar).

La aplicación fue creada como parte de mi portafolio para demostrar conocimientos en:

Programación orientada a objetos (POO)

Manejo de bases de datos con JDBC

Diseño de interfaces gráficas con Java Swing

Validación de datos y gestión de errores

Integración de frontend (Swing) y backend (MySQL)

⚙️ Tecnologías utilizadas

Lenguaje: Java 17

Interfaz gráfica: Swing

Base de datos: MySQL (Workbench para administración)

Conexión: JDBC (mysql-connector-j)

IDE utilizado: IntelliJ IDEA / NetBeans

🗄️ Conexión a la base de datos

La aplicación se conecta a una base de datos MySQL mediante JDBC:

La tabla principal se llama contactos, con los siguientes campos:
id, nombre, apellidos, telefono_movil, telefono_fijo, email, direccion, fecha_nacimiento, notas.

La clase GestorBD se encarga de todas las operaciones con la base de datos:

agregarContacto(...)

listarContactos()

modificarContacto(...)

eliminarContacto(int id)

buscarContactos(String criterio)


🖼️ Capturas y explicación de funcionalidades

La ventana Principal:

<img width="1277" height="767" alt="Captura de pantalla 2025-10-16 a las 19 49 03" src="https://github.com/user-attachments/assets/506b4b03-730c-443a-a247-1c91949aa1c8" />

🧍‍♂️ Añadir Contacto

<img width="1277" height="765" alt="Captura de pantalla 2025-10-16 a las 19 49 25" src="https://github.com/user-attachments/assets/515ec0bf-f321-4604-8912-603c0b27afe7" />


El usuario puede registrar un nuevo contacto rellenando los campos obligatorios.
Al pulsar “Añadir Contacto”, los datos se envían a la base de datos MySQL a través del método agregarContacto().
Se realiza una validación básica para evitar campos vacíos o correos duplicados.

📋 Listar Contactos

<img width="1277" height="767" alt="Captura de pantalla 2025-10-16 a las 19 49 03" src="https://github.com/user-attachments/assets/2ef9e39a-50ff-462e-934a-cd81f79aa17f" />

Muestra todos los contactos almacenados en la base de datos.
Cada fila representa un registro con sus datos personales.
Se cargan mediante el método listarContactos() y se muestran en una JTable con estilo moderno y filas alternadas para mejorar la lectura.

✏️ Modificar Contacto

<img width="1276" height="766" alt="Captura de pantalla 2025-10-16 a las 19 49 50" src="https://github.com/user-attachments/assets/ff693105-cbea-45a1-9811-7a241f63d62f" />
<img width="1276" height="764" alt="Captura de pantalla 2025-10-16 a las 19 50 09" src="https://github.com/user-attachments/assets/9adf5ff0-8eb9-4cff-aee0-08bd246e4903" />


Permite editar los datos de un contacto existente.
Se selecciona una fila de la tabla y se abre una ventana con los campos rellenos para modificar.
Los cambios se actualizan con modificarContacto(id, ...) directamente en la base de datos.

🗑️ Eliminar Contacto

<img width="1279" height="769" alt="Captura de pantalla 2025-10-16 a las 19 50 44" src="https://github.com/user-attachments/assets/f4bfa229-654e-4891-b4d6-d831b8bc9fdf" />
<img width="1278" height="769" alt="Captura de pantalla 2025-10-16 a las 19 50 52" src="https://github.com/user-attachments/assets/35e5fd36-2ec3-439e-bbc0-679c813e0fdd" />


El usuario puede eliminar un contacto seleccionado.
Antes de borrar, el sistema muestra un diálogo de confirmación para evitar eliminaciones accidentales.
Internamente se llama al método eliminarContacto(id) que ejecuta un DELETE en MySQL.

🔍 Buscar Contactos

<img width="1277" height="768" alt="Captura de pantalla 2025-10-16 a las 19 51 14" src="https://github.com/user-attachments/assets/4c2c382d-879a-4108-9266-f2ece3a7364f" />


Permite buscar contactos por nombre, apellido o cualquier palabra clave.
El método buscarContactos(criterio) devuelve los registros coincidentes y los muestra en la tabla.
Ideal para encontrar rápidamente una persona dentro de una lista grande.

🎨 Interfaz gráfica moderna

Diseño limpio con botones de colores según la acción (añadir, eliminar, listar, etc.)

Filas alternadas en la tabla para mejorar legibilidad

Íconos y emojis para una experiencia visual más intuitiva

Compatible con macOS, Windows y Linux

🧠 Aprendizaje obtenido

Durante el desarrollo de este proyecto, reforcé mis conocimientos en:

Conexión entre Java y MySQL con JDBC

Gestión de errores y validación de datos

Uso de JTable y DefaultTableModel para representar información dinámica

Diseño de interfaces visuales limpias y funcionales

Principios básicos de CRUD en aplicaciones reales
