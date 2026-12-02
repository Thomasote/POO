# Actividad 4 - Programación Orientada a Objetos

Universidad Nacional de Colombia - Sede Medellín  
Estudiante: Thomas Ramírez Jaramillo  
Docente: Walter Hugo Arboleda Mazo  
Periodo: 2026-2S

## Excepciones y lectura de archivos

| Ejercicio | Programa | Evidencia |
| --- | --- | --- |
| 6.4 | [Prueba de excepciones](codigo/PruebaExcepciones.java) | [Interfaz](evidencias/excepciones.png) |
| 6.5 | [Registro de vendedor](codigo/VentanaVendedor.java) | [Interfaz](evidencias/vendedor.png) |
| 6.6 | [Cálculos numéricos](codigo/CalculosNumericos.java) | [Interfaz](evidencias/calculos.png) |
| 6.7 | [Equipo de maratón](codigo/VentanaEquipo.java) | [Interfaz](evidencias/equipo.png) |
| 6.8 | [Lectura de un archivo](codigo/LeerArchivo.java) | [Interfaz](evidencias/lectura.png) |

[Informe con resultados y diagramas](Informe_Actividad4.pdf)

## Compilar y ejecutar

Desde esta carpeta, con JDK 8 o posterior y una sesión gráfica:

```sh
mkdir bin
javac -encoding UTF-8 -d bin codigo/*.java
java -cp bin PruebaExcepciones
java -cp bin VentanaVendedor
java -cp bin CalculosNumericos
java -cp bin VentanaEquipo
java -cp bin LeerArchivo
```

Para el lector se incluye [prueba.txt](prueba.txt). Se toman 18 años cumplidos como mayoría de edad y 120 como máximo. En el ejercicio 6.6 se usa el dominio positivo solicitado en el enunciado.

Texto guía: Leonardo Bermón Angarita, *Ejercicios de programación orientada a objetos con Java y UML*.
