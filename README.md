# Sistema de Reservaciones de cr.ac.ucenfotec.bl.entities.Hotel
## Descripción
Este proyecto es un sistema sencillo de reservaciones de hotel que desarrollé en Java para aplicar los conceptos de programación orientada a objetos vistos en clase.
El programa cuenta con 50 habitaciones de diferentes tipos y precios. Permite crear una reservación para un huésped y mostrar sus datos junto con el costo total de la estadía.

## Clases del proyecto
- **cr.ac.ucenfotec.bl.entities.Hotel:** contiene las habitaciones y registra las reservaciones.
- **cr.ac.ucenfotec.bl.entities.Habitacion:** guarda la información de cada habitación.
- **cr.ac.ucenfotec.bl.entities.Huesped:** guarda los datos del huésped.
- **cr.ac.ucenfotec.bl.entities.Reservacion:** contiene la información de la reservación.
- **Main:** ejecuta un ejemplo de reservación.

## Cómo ejecutar el programa
1. Abrir el proyecto en IntelliJ IDEA.
2. Agregar el archivo JAR de MySQL Connector/J a las dependencias del módulo.
3. Ejecutar `src/creacion_tablas.sql` en MySQL para crear la base de datos y la tabla.
4. Configurar el usuario y la contraseña de MySQL en `src/cr/ac/ucenfotec/db.properties` o usar las variables `HOTEL_DB_USUARIO` y `HOTEL_DB_CLAVE`.
5. Ejecutar `Main.java` desde IntelliJ IDEA para abrir el menú.

## Diagrama UML
El diagrama de clases se encuentra en el archivo `DiagramaClasesReservacionesHotel.drawio.pdf`.