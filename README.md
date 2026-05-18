# 🛒 Proyecto Java — Simulación de Supermercado con Concurrencia (Versión Gráfica)

## 📁 Estructura del Proyecto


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

    ---

# 🚀 Cómo Ejecutarlo en VS Code

## ✅ 1. Instala:

* Extension Pack for Java

---

## ✅ 2. Abre la carpeta del proyecto

---

## ✅ 3. Ejecuta Main.java

Presiona:

```text
Run ▶
```

---

# 🔥 Qué Hace el Proyecto

✅ Simula múltiples cajeras
✅ Usa concurrencia con Threads
✅ Procesa clientes simultáneamente
✅ Calcula tiempos de compra
✅ Muestra productos y costos
✅ Interfaz gráfica moderna con Swing

---

# 🧠 Dónde Está la Concurrencia

```java
cajera1.start();
cajera2.start();
cajera3.start();
```

Cada cajera ejecuta un hilo independiente simultáneamente.

---

# 🎯 Requisitos Cumplidos

| Requisito             | Estado |
| --------------------- | ------ |
| Varias cajeras        | ✅      |
| Clientes simultáneos  | ✅      |
| Tiempo total de cobro | ✅      |
| Productos y costos    | ✅      |
| Concurrencia en Java  | ✅      |
| Interfaz gráfica      | ✅      |

---

# 🎤 Explicación para la Exposición

"La concurrencia fue implementada mediante Threads en Java. Cada cajera representa un hilo independiente que procesa productos simultáneamente, permitiendo mejorar la eficiencia del sistema y reducir tiempos de espera."
