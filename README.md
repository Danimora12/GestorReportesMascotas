# 🐾 Gestor de Reportes de Mascotas

**Aplicación de consola en Java** desarrollada para gestionar reportes de mascotas perdidas y encontradas, implementando los principios de **programación orientada a objetos (POO)**, validaciones con **expresiones regulares**, y manejo de errores mediante excepciones.

---

## 🧠 Descripción general

El proyecto fue desarrollado como parte del curso **Programación Intermedia (00824)** de la **UNED (III Cuatrimestre 2025)**.  
El objetivo fue crear una aplicación modular y funcional que permitiera al refugio *“Huellas Felices”* administrar reportes de mascotas perdidas y halladas, con funcionalidades de registro, consulta, actualización y generación de coincidencias automáticas.

---

## ⚙️ Funcionalidades principales

- **Registro de reportes:** ingreso de información validada (cédula, teléfono, especie, zona, etc.).
- **Consultas dinámicas:** búsqueda por ID del reportante, especie o zona.
- **Reportes automáticos:**
  - Reporte general con todos los casos.
  - Reporte agrupado por tipo (PDR/ENC) y especie (DOG/CAT).
  - Reporte de coincidencias entre mascotas perdidas y encontradas.
- **Actualización de reportes:** permite modificar información o cambiar el estado del reporte.
- **Validaciones con expresiones regulares:** para formatos específicos de datos.
- **Manejo de excepciones:** control de errores con `try...catch`.
- **Menú interactivo:** sistema de consola con navegación sencilla y persistente.

---

## 🧩 Tecnologías utilizadas

| Herramienta | Uso principal |
|--------------|----------------|
| **Java SE** | Lenguaje de programación |
| **NetBeans IDE** | Entorno de desarrollo |
| **ArrayList** | Estructura de datos dinámica |
| **Regex (`Pattern` / `Matcher`)** | Validaciones de formato |
| **POO (Clases, objetos, encapsulación)** | Diseño modular del sistema |

---

## 🧱 Arquitectura del sistema

El sistema se organiza en distintas clases según su responsabilidad:

| Clase | Descripción |
|-------|--------------|
| `ReporteMascota` | Clase principal del dominio; representa un reporte de mascota. |
| `GestorReportes` | Controla las operaciones CRUD sobre los reportes. |
| `Validador` | Implementa expresiones regulares y validaciones. |
| `Main` | Clase principal con el menú interactivo. |

🔗 Portafolio completo: [Ver en Notion] https://www.notion.so/Hi-I-m-Daniel-Mora-1e6fd0055e8980fcb0d2d2db6c50786a?source=copy_link
