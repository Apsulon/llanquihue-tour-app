# 🧠 Actividad Formativa Semana 6 – Desarrollo Orientado a Objetos I

**Proyecto LlanquihueTourApp – Creando jerarquías de clases con herencia simple**

## 👤 Autor del proyecto

- **Nombre completo:** Daniel Flores Elizondo
- **Sección:** 2026_204_OL_PRY2202_24684769_PCT
- **Carrera:** Analista Programador Computacional
- **Sede:** Campus Online

---

## 📘 Descripción general del sistema

Este proyecto corresponde a la actividad formativa de la semana 6 de la asignatura Desarrollo Orientado a Objetos I, y continúa el trabajo de las semanas anteriores. Es el sistema de la agencia de turismo Llanquihue Tour, ubicada en la Región de Los Lagos.

### Objetivo de esta semana

El objetivo es aplicar herencia simple para representar los distintos servicios turísticos que ofrece la agencia. Todos tienen un nombre y una duración en horas, pero cada tipo de servicio agrega un dato propio. Por eso se creó una clase base con los atributos comunes y tres subclases que la extienden.

Cada subclase usa `super(...)` en su constructor para reutilizar los atributos de la clase base, y sobrescribe `toString()` para mostrar toda su información.

```
ServicioTuristico
├── RutaGastronomica
├── PaseoLacustre
└── ExcursionCultural
```

---

## 🧩 Clases creadas

| Clase | Hereda de | Atributos |
|---|---|---|
| `ServicioTuristico` | — | `nombre` y `duracionHoras` (comunes a todos los servicios) |
| `RutaGastronomica` | `ServicioTuristico` | `numeroDeParadas` |
| `PaseoLacustre` | `ServicioTuristico` | `tipoEmbarcacion` |
| `ExcursionCultural` | `ServicioTuristico` | `lugarHistorico` |

Además, la clase `GestorServicios` (paquete `data`) crea los servicios de prueba de cada tipo, y la clase `Main` (paquete `ui`) los muestra por consola.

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
- **Fecha de entrega:** [30/11/2026]

---

© Duoc UC | Escuela de Informática y Telecomunicaciones | Actividad Formativa Semana 6