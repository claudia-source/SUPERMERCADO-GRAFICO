# 🛒 Proyecto Java — Simulación de Supermercado con Concurrencia

## 📁 Estructura del Proyecto

```text
SUPERMERCADO-GRAFICO/
└── src/
    ├── model/
    │   ├── Producto.java
    │   ├── Cliente.java
    │   └── Cajera.java
    │
    ├── view/
    │   └── VentanaSupermercado.java
    │
    └── Main.java
🚀 Cómo Ejecutarlo en VS Code
✅ 1. Instalar
Extension Pack for Java
✅ 2. Abrir la carpeta del proyecto

Abrir la carpeta SUPERMERCADO-GRAFICO en VS Code.

✅ 3. Ejecutar Main.java

Presionar:

Run ▶
🔥 Funcionalidades

✅ Simulación de múltiples cajeras
✅ Uso de concurrencia con Threads
✅ Procesamiento simultáneo de clientes
✅ Cálculo de tiempos de compra
✅ Visualización de productos y costos
✅ Interfaz gráfica con Swing

🧠 Implementación de Concurrencia
cajera1.start();
cajera2.start();
cajera3.start();

Cada cajera ejecuta un hilo independiente simultáneamente.

🎯 Requisitos Cumplidos
Requisito	Estado
Varias cajeras	✅
Clientes simultáneos	✅
Tiempo total de cobro	✅
Productos y costos	✅
Concurrencia en Java	✅
Interfaz gráfica	✅

🎤 Explicación

La concurrencia fue implementada mediante Threads en Java. Cada cajera representa un hilo independiente que procesa productos simultáneamente, permitiendo mejorar la eficiencia del sistema y reducir tiempos de espera.