# Ejercicios de Hibernate

Práctica de Acceso a Datos, UD03 Correspondencia Objeto-Relacional.

Los cuatro proyectos Maven son independientes. Abre en IntelliJ el pom.xml de cada carpeta.

| Proyecto | Base de datos | Script del profesor |
| --- | --- | --- |
| 01-Localidades | geografia | 1_geografia.sql |
| 02-Colegio | Colegio | 2_colegio.sql |
| 03-Retenciones | empleado | 3_empleado.sql |
| 04-Aseguradora | aseguradora | 4_aseguradora.sql |

1. Crea las bases de datos de prácticas con los scripts facilitados. Antes de importar, verifica que no contienen datos propios que quieras conservar: algunos scripts incluyen DROP DATABASE.
2. En cada proyecto, abre src/main/resources/hibernate.cfg.xml y sustituye CAMBIAR_CONTRASENA por la contraseña de tu servidor MySQL. No subas la contraseña a GitHub.
3. Recarga Maven y ejecuta Main.java.

Se utilizan Java 17, Hibernate 6.6.22.Final y MySQL Connector/J 9.4.0, tal y como figuran en los apuntes. El ejercicio 3 utiliza la base empleado porque es la que crea el script entregado. Su tabla retenciones se vuelve a calcular en cada ejecución.

Para repetir la prueba del ejercicio 2, restaura una copia inicial de los datos: se procesan los cambios existentes y no se marcan como aplicados.

La suma y la media de la aseguradora se calculan sobre el coste de asistencia, que es el nombre de la columna en el script.
