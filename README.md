# GESTOR DE PARQUE TEMÁTICO

## Descripción General
Sistema en Java para gestionar atracciones de un parque temático. Implementa 
consultas, listados ordenados y simulación (secuencial y concurrente) con interfaz gráfica.

**Autor:** Nicolas Isaza Sierra  
**Universidad:** UMNG - Cajicá  
**Materia:** Programación III  

---

## Funcionalidades Principales

- LISTAR: Muestra todas las atracciones ordenadas por duración ascendente  
- CONSULTAR [nombre]: Muestra datos de una atracción y promedio de espera  
- SIMULAR: Simula apertura/cierre de todas las atracciones (secuencial y concurrente)  
- GUI: Interfaz gráfica con Swing para interacción visual  

---

## Estructura del Proyecto

```
GestorParqueTematico/
├── src/
│   └── gestorparque/
│       ├── Atraccion.java
│       ├── RegistroVisita.java
│       ├── GestorParque.java
│       ├── Main.java
│       └── GestorParqueGUI.java
├── entrada_ejemplo.csv
└── README.md
```

---

## Cómo Compilar

### Desde IntelliJ IDEA:
1. Abrir proyecto: File → Open → Seleccionar la carpeta GestorParqueTematico
2. Build → Build Project

### Desde línea de comandos:
```bash
cd GestorParqueTematico/src
javac gestorparque/*.java
```

---

## Cómo Ejecutar

### Versión por Consola:
```bash
cd GestorParqueTematico/src
java gestorparque.Main ../../entrada_ejemplo.csv
```

O sin archivo (lee desde entrada estándar):
```bash
java gestorparque.Main
```

### Versión GUI:
```bash
cd GestorParqueTematico/src
java gestorparque.GestorParqueGUI
```

---

## Formato de Entrada

```
[número_atracciones]
[nombre],[capacidad],[duración]
...
[número_registros]
[visitante],[atracción],[tiempo_espera]
...
[COMANDO1]
[COMANDO2]
...
*
```

Ejemplo incluido en entrada_ejemplo.csv del repositorio.

---

## Formato de Salida

- LISTAR: cada línea muestra "Nombre Capacidad Duración Promedio"
- CONSULTAR [nombre]: muestra primero el promedio (entero) y luego la lista de visitantes (uno por línea). Si no hay visitantes muestra "0 visitantes" en consola o "No hay visitantes registrados." en la GUI.
- SIMULAR: secuencia de líneas con "Atracción ABIERTA" / "Atracción CERRADA"

---

## Notas Técnicas

- La GUI usa una fuente monoespaciada para presentar listados en formato tabular.
- La simulación concurrente utiliza hilos para mostrar un posible intercalado en apertura/cierre.
- Consulte los JavaDocs en las clases para más detalles.

---

## Nuevas funcionalidades (interacción)

- Consola:
  - AGREGAR nombre,atraccion,tiempo  (o AGREGAR_VISITA ...) -> registra una visita inmediata
  - GENERAR_ALEATORIO n  -> genera n visitantes aleatorios (espera entre 5 y 30 minutos)
  - VISITAS -> muestra todos los registros: "nombre atraccion tiempo"
  - LISTAR, CONSULTAR <atraccion>, SIMULAR siguen disponibles

- GUI:
  - Panel de control con:
    - Selector de atracción
    - Campo "Visitante" y spinner "Espera" + botón "Agregar Visita"
    - Spinner "Generar aleatorios" + botón "Generar"
  - LISTAR muestra además los registros de visitas
  - CONSULTAR muestra visitantes con tiempos (nombre - tiempo)

**Última actualización:** Noviembre 2025
