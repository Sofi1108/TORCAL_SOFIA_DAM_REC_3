PREGUNTA 1
Explica cómo funciona la relación 1:N entre Soc e Incidente tanto en SQL como en Java.

SQL: Se crea una FK en la tabla INCIDENTES llamada SOCS_ID que apunta a la PK (ID) de la tabla SOCS
JAVA: La clase INCIDENTE tiene una referencia al objeto 
SOC (private Soc soc;). Cuando el DAO 
lee de la BD, mapea el SOC_ID creando 
un objeto soc y asignándoselo a incidente

PREGUNTA 2
Explica por qué en Java utilizamos:
private Soc soc;
y no:
private int socId;

Porque así guardamos el objeto entero, si no tendríamos 
que hacer otra consulta aparte, con los objetos podemos 
usar por ejemplo incidente.getNombre().getSoc()

PREGUNTA 3
Explica qué ventaja aporta PreparedStatement frente a concatenar SQL manualmente.

Previene inyecciones SQL y tiene más rendimiento, porque la BD precompila la consulta