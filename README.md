# 🧠 Actividad Formativa Semana 7 – Desarrollo Orientado a Objetos I

**Proyecto LlanquihueTourApp – Aplicando Herencia y Polimorfismo**

## 👤 Autor del proyecto

- **Nombre completo:** Daniel Flores Elizondo
- **Sección:** 2026_204_OL_PRY2202_24684769_PCT
- **Carrera:** Analista Programador Computacional
- **Sede:** Campus Online

---

## 📘 Descripción general del sistema

Este proyecto corresponde a la actividad formativa de la semana 7 de la asignatura Desarrollo Orientado a Objetos I, y continúa el trabajo de las semanas anteriores. Es el sistema de la agencia de turismo Llanquihue Tour, ubicada en la Región de Los Lagos.

### Objetivo de esta semana

El objetivo es aplicar polimorfismo y el uso de colecciones genéricas sobre la jerarquía de clases creada anteriormente. Se almacena distintos tipos de servicios turísticos en una misma colección de tipo `List<ServicioTuristico>` y se recorren de forma polimórfica, invocando el método `mostrarInformacion()` sobrescrito en cada subclase.

```
ServicioTuristico
├── RutaGastronomica
├── PaseoLacustre
└── ExcursionCultural
```

---

## 🧩 Clases creadas / modificadas

| Clase | Hereda de | Atributos / Métodos principales |
|---|---|---|
| `ServicioTuristico` | — | `nombre`, `duracionHoras` + método `mostrarInformacion()` |
| `RutaGastronomica` | `ServicioTuristico` | `numeroDeParadas` + sobrescribe `mostrarInformacion()` |
| `PaseoLacustre` | `ServicioTuristico` | `tipoEmbarcacion` + sobrescribe `mostrarInformacion()` |
| `ExcursionCultural` | `ServicioTuristico` | `lugarHistorico` + sobrescribe `mostrarInformacion()` |

Además, la clase `GestorServicios` (paquete `data`) crea una lista polimórfica con al menos cinco servicios y los recorre usando un ciclo `for-each`, llamando al método `mostrarInformacion()` desde una referencia de tipo `ServicioTuristico`.

Del trabajo de las semanas anteriores se mantienen las clases `Tour`, `Guia`, `Transporte`, `GestorDatos` y `GestorColecciones`.

---

## 📁 Estructura del proyecto

```
📁 LlanquihueTourApp
├── src/
│   ├── cl/llanquihuetourapp/
│   │   ├── data/
│   │   │   ├── GestorDatos.java         # Lee tours.txt (semanas anteriores)
│   │   │   └── GestorServicios.java     # Crea los servicios de prueba
│   │   ├── model/
│   │   │   ├── ServicioTuristico.java   # Superclase
│   │   │   ├── RutaGastronomica.java    # Subclase
│   │   │   ├── PaseoLacustre.java       # Subclase
│   │   │   ├── ExcursionCultural.java   # Subclase
│   │   │   ├── Tour.java
│   │   │   ├── Guia.java
│   │   │   └── Transporte.java
│   │   ├── service/
│   │   │   └── GestorColecciones.java
│   │   └── ui/
│   │       └── Main.java                # Clase principal
│   └── resources/
│       └── tours.txt                    # Datos de los tours
└── README.md
```

---

## ⚙️ Instrucciones para ejecutar la clase Main

1. Clona el repositorio desde GitHub:

```
git clone https://github.com/Apsulon/llanquihue-tour-app.git
```

2. Abre el proyecto en IntelliJ IDEA (necesitas JDK 11 o superior).
3. Abre la clase `Main`, que está en `cl/llanquihuetourapp/ui/Main.java`, y ejecútala.
4. En la consola aparecen los tours cargados desde el archivo, los servicios turísticos de prueba (rutas gastronómicas, paseos lacustres y excursiones culturales), el historial, la búsqueda por nombre y los tours con precio mayor a 25.000.

El programa busca el archivo en `src/resources/tours.txt`, así que debe ejecutarse desde la carpeta del proyecto. IntelliJ lo hace así por defecto.

---

- **Repositorio GitHub:** https://github.com/Apsulon/llanquihue-tour-app
- **Fecha de entrega:** [07/12/2026]

---

© Duoc UC | Escuela de Informática y Telecomunicaciones | Actividad Formativa Semana 7