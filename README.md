
# 🧠 Actividad Sumativa Semana 8 – Desarrollo Orientado a Objetos I

**Proyecto LlanquihueTourApp – Integrando interfaces, polimorfismo y estructuras dinámicas**

## 👤 Autor del proyecto

- **Nombre completo:** Daniel Flores Elizondo
- **Sección:** 2026_204_OL_PRY2202_24684769_PCT
- **Carrera:** Analista Programador Computacional
- **Sede:** Campus Online

---

## 📘 Descripción general del sistema

Este proyecto corresponde a la actividad sumativa de la semana 8 de la asignatura Desarrollo Orientado a Objetos I, y continúa el trabajo de las semanas anteriores. Es el sistema de la agencia de turismo Llanquihue Tour, ubicada en la Región de Los Lagos.

Esta semana se agregaron otras entidades que la agencia necesita gestionar: guías turísticos, transportes y colaboradores externos. Todas cumplen un mismo contrato, la interfaz `Registrable`, y por eso se pueden guardar juntas en una misma colección y mostrar de la misma forma.

El sistema permite:

- Guardar guías, transportes y colaboradores externos en una sola lista (`ArrayList<Registrable>`).
- Reconocer con `instanceof` de qué tipo es cada objeto de la lista.
- Ingresar nuevas entidades desde una ventana con cuadros de diálogo (`JOptionPane`) y mostrar las que ya existen.

---

## 🧩 Clases e interfaces utilizadas

| Clase / interfaz | Paquete | Para qué sirve |
|---|---|---|
| `Registrable` (interfaz) | `model` | Contrato común: declara el método `mostrarResumen()` |
| `Persona` | `model` | Superclase de `Guia` y `ColaboradorExterno` (nombre y teléfono) |
| `Guia` | `model` | Hereda de `Persona` e implementa `Registrable` |
| `ColaboradorExterno` | `model` | Hereda de `Persona` e implementa `Registrable` |
| `Transporte` | `model` | Implementa `Registrable` |
| `GestorEntidades` | `data` | Guarda las entidades en un `ArrayList<Registrable>` y las recorre usando `instanceof` |
| `VentanaPrincipal` | `ui` | Menú y formularios con `JOptionPane` |
| `Main` | `ui` | Clase principal |

De las semanas anteriores se mantienen `ServicioTuristico` con sus subclases (`RutaGastronomica`, `PaseoLacustre` y `ExcursionCultural`), `Tour`, `GestorDatos`, `GestorServicios` y `GestorColecciones`.

---

## 📁 Estructura del proyecto

```
📁 LlanquihueTourApp
├── src/
│   ├── cl/llanquihuetourapp/
│   │   ├── data/
│   │   │   ├── GestorDatos.java
│   │   │   ├── GestorEntidades.java      # Colección de Registrable e instanceof
│   │   │   └── GestorServicios.java
│   │   ├── model/
│   │   │   ├── Registrable.java          # Interfaz
│   │   │   ├── Persona.java              # Superclase
│   │   │   ├── Guia.java
│   │   │   ├── ColaboradorExterno.java
│   │   │   ├── Transporte.java
│   │   │   ├── ServicioTuristico.java
│   │   │   ├── RutaGastronomica.java
│   │   │   ├── PaseoLacustre.java
│   │   │   ├── ExcursionCultural.java
│   │   │   └── Tour.java
│   │   ├── service/
│   │   │   └── GestorColecciones.java
│   │   └── ui/
│   │       ├── Main.java                 # Clase principal
│   │       └── VentanaPrincipal.java     # Interfaz gráfica
│   └── resources/
│       └── tours.txt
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
4. Primero aparecen en la consola los tours, los servicios turísticos y las colecciones de las semanas anteriores. Después se abre una ventana con el menú.
5. Desde el menú puedes ingresar un guía, un transporte o un colaborador externo, y elegir "Mostrar todas las entidades". Esa lista se muestra en la consola.

El programa busca el archivo en `src/resources/tours.txt`, así que debe ejecutarse desde la carpeta del proyecto. IntelliJ lo hace así por defecto.

---

- **Repositorio GitHub:** https://github.com/Apsulon/llanquihue-tour-app
- **Fecha de entrega:** [13/12/2026]

---

© Duoc UC | Escuela de Informática y Telecomunicaciones | Actividad Sumativa Semana 8