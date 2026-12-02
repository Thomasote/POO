# Actividad 5 - Programación Orientada a Objetos

Universidad Nacional de Colombia - Sede Medellín  
Estudiante: Thomas Ramírez Jaramillo  
Docente: Walter Hugo Arboleda Mazo  
Periodo: 2026-2S

## Nómina y hotel

| Ejercicio | Programa | Evidencia |
| --- | --- | --- |
| 8.4 | [Nómina de empleados](codigo/VentanaNomina.java) | [Interfaz](evidencias/nomina.png) |
| 8.5 | [Recepción del hotel](codigo/VentanaHotel.java) | [Interfaz](evidencias/hotel.png) |

[Informe con resultados y diagramas](Informe_Actividad5.pdf)

## Compilar y ejecutar

Desde esta carpeta, con JDK 8 o posterior y una sesión gráfica:

```sh
mkdir bin
javac -encoding UTF-8 -d bin codigo/*.java
java -cp bin VentanaNomina
java -cp bin VentanaHotel
```

En Nómina, usa el menú para agregar empleados, calcular el total y exportar `Nómina.txt`. En Hotel, selecciona una habitación para el ingreso y usa Recepción → Salida de huéspedes para liquidar la estancia. Las fechas se escriben como `AAAA-MM-DD`. Los datos del hotel y de la nómina permanecen en memoria durante la sesión.

Texto guía: Leonardo Bermón Angarita, *Ejercicios de programación orientada a objetos con Java y UML*.
