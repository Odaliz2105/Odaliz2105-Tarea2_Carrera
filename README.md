Claro, te hago un README bien estructurado y entendible, como para que lo subas directo a tu repo y se vea profesional 👇

---

# 🏎️ CarroCarrera - Simulación con Hilos en JavaFX

## 📌 Descripción

Este proyecto consiste en una simulación de una carrera de autos desarrollada en **JavaFX**, donde cada carro es representado como un hilo independiente.

El objetivo principal es demostrar el uso de **hilos (multithreading)** en Java dentro de una interfaz gráfica, permitiendo que múltiples objetos se ejecuten de manera concurrente.

---

## 🎯 Objetivos

* Aplicar conceptos de **programación concurrente** usando hilos.
* Simular una carrera donde varios autos avanzan al mismo tiempo.
* Integrar **JavaFX** para representar visualmente el movimiento.
* Entender cómo interactúan los hilos con la interfaz gráfica.

---

## 🧠 Conceptos utilizados

* **Threads (Hilos)** → Cada carro corre en un hilo distinto.
* **Concurrencia** → Todos los carros avanzan simultáneamente.
* **JavaFX** → Interfaz gráfica para visualizar la carrera.
* **Control de tiempo** → Uso de `sleep()` para simular velocidades distintas.

💡 *¿Por qué usar hilos aquí?*
Porque en una carrera real todos los autos se mueven al mismo tiempo. Si no usaras hilos, los carros avanzarían uno por uno (lo cual no tendría sentido en la simulación).

---

## 🏗️ Estructura del Proyecto

```
CarroCarrera/
│── src/
│   ├── (clases del proyecto)
│── .idea/
│── .gitignore
│── CarroCarrera.iml
```

---

## ⚙️ Requisitos

* Java JDK 17 o superior
* JavaFX SDK
* IntelliJ IDEA (recomendado)

---

## ▶️ Ejecución

1. Clonar el repositorio:

```bash
git clone https://github.com/Odaliz2105/Odaliz2105-Tarea2_Carrera.git
```

2. Abrir el proyecto en IntelliJ.

3. Configurar JavaFX (VM Options), por ejemplo:

```
--module-path /ruta/javafx/lib --add-modules javafx.controls,javafx.fxml
```

4. Ejecutar la clase principal.

---

## 🏁 Funcionamiento

* Cada carro inicia en una posición inicial.
* Se ejecuta como un hilo independiente.
* Avanza con una velocidad aleatoria.
* Gana el carro que llega primero a la meta.

---

## 🚀 Posibles mejoras

* Agregar botón de inicio/pausa.
* Mostrar ganador en pantalla.
* Personalizar velocidad de cada carro.
* Añadir más carros dinámicamente.
* Implementar sincronización para evitar conflictos.

---

## 👩‍💻 Autor

* Odaliz Balseca Valencia

---

## 📚 Contexto académico

Proyecto desarrollado para la materia de **Aplicaciones Distribuidas**, enfocado en el aprendizaje de:

* Hilos
* Concurrencia
* Simulación de procesos


