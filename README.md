<p align="center">
  <img src="docs/pdf/logo-unal.jpg" alt="Escudo UNAL" width="180">
</p>

# Programación Orientada a Objetos (2026-2S)

## Datos de la Entrega
- **Universidad:** Universidad Nacional de Colombia
- **Actividad:** Actividad 4 - Desarrollo de Ejercicios con Interfaz Gráfica de Usuario
- **Estudiante:** José Alejandro Gómez Berrío
- **Docente:** Walter Hugo Arboleda Mazo

---

## Descripción del Proyecto
Este repositorio contiene la implementación en **Java** con interfaz gráfica de usuario (**Swing**) de los 5 ejercicios programados para la **Actividad 4**, separando la lógica de negocio (`poo.activity4.logic`) de la interfaz gráfica (`poo.activity4.gui`), junto con los diagramas UML de clases y casos de uso y el informe consolidado en PDF.

---

## Estructura del Repositorio
- **`activity4.poo/`**: Proyecto en Apache NetBeans con los paquetes `poo.activity4.logic` y `poo.activity4.gui`.
- **`uml/`**: Diagramas UML de clases y casos de uso exportados en formato de imagen (`.png`) por ejercicio.
- **`docs/`**: Documento PDF consolidado (`actividad-4-poo_2.pdf`) y recursos del reporte.

---

## Ejercicios Desarrollados

| # | Ejercicio | Clases Principales | Descripción General |
|---|---|---|---|
| 1 | Ejercicio 6.4 (Pág. 400) | `ExceptionTest`, `Exercise64Frame` | Ejecución de dos bloques `try-catch-finally` (`ArithmeticException` por división entre cero y `NullPointerException` capturada por `Exception`) con visualización en Swing. |
| 2 | Ejercicio 6.5 (Pág. 406) | `Seller`, `Exercise65Frame` | Validación de edad del vendedor mediante `IllegalArgumentException` (rango válido `[0, 120]` y mayoría de edad) con formulario y alertas en Swing. |
| 3 | Ejercicio 6.6 (Pág. 412) | `NumericalCalculations`, `Exercise66Frame` | Cálculo de logaritmo neperiano y raíz cuadrada con manejo de múltiples bloques `catch` y validaciones de entrada numérica. |
| 4 | Ejercicio 6.7 (Pág. 418) | `Programmer`, `ProgrammingMarathonTeam`, `Exercise67Frame` | Registro de equipo de maratón de programación (hasta 3 integrantes) y validación de campos sin dígitos y con máximo 20 caracteres. |
| 5 | Ejercicio 6.8 (Pág. 427) | `TextFileReader`, `Exercise68Frame` | Lectura de archivos de texto línea por línea mediante `FileInputStream`, `InputStreamReader` y `BufferedReader` con manejo de `IOException` y selector en Swing. |

---

## Herramientas Utilizadas
- **Lenguaje:** Java.
- **IDE Utilizado:** Apache NetBeans.
- **Interfaz Gráfica:** Java Swing (`javax.swing`).
- **Herramienta UML:** Visual Paradigm.
