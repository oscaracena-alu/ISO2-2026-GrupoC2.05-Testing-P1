# ISO2-2026-GrupoC2.05-Testing-P1: Gestión y Tarificación de Aparcamiento

Repositorio correspondiente al **Problema 1** de la asignatura **Ingeniería del Software II** (Curso Académico 2026/2027) — Escuela Superior de Informática de Ciudad Real, Universidad de Castilla-La Mancha (UCLM).

---

## 📋 Descripción del Problema 1

El objetivo principal es implementar y validar mediante pruebas exhaustivas un sistema de cálculo del coste de estancia en un aparcamiento a partir de los datos registrados en el ticket de entrada y en el de salida.

### 🚗 Reglas de Negocio y Tarificación
- **Periodo de gracia:** Los primeros **30 minutos** de estancia son gratuitos (0,00 €).
- **Tarifa ordinaria:** Superados los primeros 30 minutos, se tarifica a razón de **0,05 € por minuto**.
- **Tope diario:** Se establece un coste máximo de **20,00 € por día natural** (o cada fracción de 24 horas, según la política definida).
- **Control de integridad y excepciones:**
  - Si la fecha/hora de salida es anterior a la fecha/hora de entrada, se debe lanzar una excepción específica de dominio.
  - El paso de argumentos nulos (`null`) debe ser interceptado y controlado mediante excepciones adecuadas.
  - Las validaciones deben reforzarse a nivel de constructor para garantizar la encapsulación e inmutabilidad de los objetos de valor (*Value Objects* / Tickets).

### 🏛️ Principios de Diseño
- **Principios SOLID:** Código desacoplado, modular y de alta cohesión.
- **Separación de capas:** Separación estricta entre la **lógica de negocio/dominio** y la **interfaz de usuario** (CLI).
- **Entrada/Salida por consola:** Componente independiente para lectura por teclado y renderizado de resultados en terminal.

---

## 👥 Reparto del Flujo de Trabajo por Parejas

De acuerdo con las directrices de la práctica y el modelo colaborativo, el trabajo se divide en tres fases secuenciales:

| Fase | Tarea | Rama Git | Responsables |
| :--- | :--- | :--- | :--- |
| **Paso 1** | **Implementación del programa** (Maven, lógica de dominio, CLI, desacoplamiento, SOLID) | `develop` | **Sub-equipo 1:** Óscar Aceña Herrera y Rodrigo Juanes Díaz-Carralero |
| **Paso 2** | **Diseño de casos de prueba teóricos** (Clases de equivalencia, límites, MC/DC, combinatoria, informe LaTeX/PDF) | Documentación (`documents/`) | **Sub-equipo 2:** Gabriel Martín García-Aranda y Miguel Ángel León Mata |
| **Paso 3** | **Implementación de pruebas en JUnit** (Tests unitarios en `src/test/java`, informes JaCoCo y Surefire, cobertura $\ge 80\%$) | `hotfix` | **Sub-equipo 3:** Pedro Molero Arenas, Rubén León Castellanos y Javier Prieto Jaime |

> **Nota:** Todos los miembros del Grupo C2.05 participan en el proyecto global rotando sus roles entre los Problemas 1, 2 y 3.

---

## 📁 Estructura del Repositorio

```text
ISO2-2026-GrupoC2.05-Testing-P1/
├── .github/
│   └── workflows/
│       └── maven.yml               # Pipeline de CI (Build y test en Java 21)
├── documents/
│   ├── T2_ESP_2026-27v1.1.pdf      # Enunciado oficial de la práctica
│   ├── ISO2-2026-GrupoC2.05-Testing-P1.tex # Memoria técnica en LaTeX (Paso 2)
│   └── Makefile                    # Compilación automatizada de la memoria en PDF
├── src/
│   ├── main/
│   │   └── java/
│   │       └── es/uclm/esi/iso2/parking/
│   │           ├── domain/         # Tickets, cálculo de tarifas y validaciones
│   │           ├── exceptions/     # Excepciones de negocio y validación
│   │           └── ui/             # Interfaz de usuario por línea de comandos (CLI)
│   └── test/
│       └── java/
│           └── es/uclm/esi/iso2/parking/
│               └── domain/         # Batería de pruebas unitarias en JUnit
├── pom.xml                         # Configuración Maven (Java 21, JUnit 5, JaCoCo, Surefire)
└── README.md                       # Documentación principal del repositorio
```

---

## ⚙️ Requisitos del Entorno

- **Java Development Kit (JDK):** Versión 21 (LTS)
- **Apache Maven:** Versión 3.9+
- **LaTeX / latexmk:** (Opcional, para compilar la documentación en `documents/`)

---

## 🚀 Compilación, Ejecución y Testing

### 1. Compilación del proyecto
```bash
mvn clean compile
```

### 2. Ejecución y uso del cliente (CLI)

Tras compilar el proyecto, ejecuta la clase principal `CalculadoraParking`:
```bash
java -cp target/classes es.uclm.esi.iso2.parking.ui.CalculadoraParking
```

El programa solicitará por teclado la fecha y hora de entrada y de salida en formato **`dd/MM/yyyy HH:mm`** (por ejemplo, `24/11/2026 10:00`):

```text
Bienvenido a la calculadora de parking
Introduce la fecha y hora de entrada (dd/mm/yyyy hh:mm):
24/11/2026 10:00
Introduce la fecha y hora de salida (dd/mm/yyyy hh:mm):
24/11/2026 11:30
El coste total de la estancia es: 3.0
```

- Si el formato de fecha/hora no coincide con `dd/MM/yyyy HH:mm`, se lanzará `DateTimeParseException`.
- Si la fecha de salida es anterior a la de entrada, se lanzará `InvalidStayPeriodException`.

### 3. Ejecución de las pruebas unitarias
```bash
mvn test
```

### 4. Generación del informe de cobertura (JaCoCo)
```bash
mvn clean verify
```
Los informes generados se encontrarán en:
- **Surefire:** `target/surefire-reports/`
- **JaCoCo:** `target/site/jacoco/index.html`

> 🎯 **Objetivo de cobertura:** Cobertura de código y ramas $\ge 80\%$ en los métodos críticos de negocio.

### 5. Compilación de la memoria técnica en PDF
```bash
cd documents
make
```

---

## 🌿 Política de Ramas

- `main`: Código final validado, con tests completos y documentación consolidada.
- `develop`: Desarrollo de la lógica de dominio y CLI (Paso 1).
- `hotfix`: Implementación de los casos de prueba JUnit, ajustes y refactorización para alcanzar la cobertura objetivo (Paso 3).

---

## 🔗 Enlaces de Interés

- **Repositorio Principal del Grupo:** [ISO26-ISO2-3C2.05](https://github.com/oscaracena-alu/ISO26-ISO2-3C2.05)
- **Hub de la Sección Testing (Wiki Principal):** [Parte Testing](https://github.com/oscaracena-alu/ISO26-ISO2-3C2.05/wiki/Parte-Testing)
- **Wiki de este Proyecto:** [Wiki Testing-P1](https://github.com/oscaracena-alu/ISO2-2026-GrupoC2.05-Testing-P1/wiki)
- **Informe de Pruebas (PDF):** [ISO2-2026-GrupoC2.05-Testing-P1.pdf](documents/ISO2-2026-GrupoC2.05-Testing-P1.pdf)
