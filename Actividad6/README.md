# Actividad 6 - Programación Orientada a Objetos

Universidad Nacional de Colombia - Sede Medellín  
Estudiante: Thomas Ramírez Jaramillo  
Docente: Walter Hugo Arboleda Mazo  
Periodo: 2026-2S

## Agenda con archivo de texto

| Ejercicio | Programa | Evidencia |
| --- | --- | --- |
| CRUD | [Agenda de contactos](codigo/VentanaAgenda.java) | [Interfaz](evidencias/agenda.png) |

[Informe con resultados y diagramas](Informe_Actividad6.pdf)

## Compilar y ejecutar

Desde esta carpeta, con JDK 8 o posterior y una sesión gráfica:

```sh
mkdir bin
javac -encoding UTF-8 -d bin codigo/*.java
java -cp bin VentanaAgenda
```

El archivo `contactos.txt` se crea en la carpeta desde donde se ejecuta el programa. Guarda un contacto por línea, con nombre y teléfono separados por tabulador. El nombre distingue mayúsculas y minúsculas. Se conservan ceros iniciales y el prefijo `+`. Para probar el ciclo, crea un contacto, consúltalo, cambia su teléfono, vuelve a consultarlo y finalmente elimínalo. El archivo `.lock` coordina escrituras entre instancias.

Material guía: [File Handling in Java with CRUD operations](https://www.geeksforgeeks.org/java/file-handling-in-java-with-crud-operations/).
