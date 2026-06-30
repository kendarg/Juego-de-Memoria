# 🎮 Juego de Memoria en Inglés

## 📌 Descripción

Este proyecto consiste en un juego de memoria desarrollado en Java utilizando la biblioteca Swing. El objetivo es que el jugador encuentre las parejas correctas entre imágenes de animales y sus nombres en inglés.

Cada pareja está compuesta por:

* Una imagen del animal.
* El nombre del animal en inglés.

El juego registra el tiempo empleado por el usuario y muestra un mensaje de felicitación cuando se encuentran todas las parejas.

---

## 🚀 Características

* Interfaz gráfica desarrollada con Java Swing.
* Pantalla de presentación con botón de inicio.
* Tablero de 18 cartas (9 parejas).
* Distribución aleatoria de las cartas en cada partida.
* Comparación automática de parejas.
* Bloqueo temporal del tablero cuando se selecciona una pareja incorrecta.
* Cronómetro para medir el tiempo de juego.
* Mensaje de finalización al completar todas las parejas.

---

## 🐾 Animales Utilizados

Las parejas del juego están formadas por los siguientes animales:

| Imagen   | Nombre en Inglés |
| -------- | ---------------- |
| Dog      | dog              |
| Cat      | cat              |
| Tiger    | tiger            |
| Elephant | elephant         |
| Frog     | frog             |
| Duck     | duck             |
| Pig      | pig              |
| Giraffe  | giraffe          |
| Rabbit   | rabbit           |

---

## 📂 Estructura de Recursos

```text
src/
└── main/
    └── resources/
        └── imagenes/
            ├── fondo.png
            ├── start.png
            ├── reverso.png
            ├── dog.png
            ├── dog_text.png
            ├── cat.png
            ├── cat_text.png
            ├── tiger.png
            ├── tiger_text.png
            ├── elephant.png
            ├── elephant_text.png
            ├── frog.png
            ├── frog_text.png
            ├── duck.png
            ├── duck_text.png
            ├── pig.png
            ├── pig_text.png
            ├── giraffe.png
            ├── giraffe_text.png
            ├── rabbit.png
            └── rabbit_text.png
```

---

## 🛠️ Tecnologías Utilizadas

* Java
* Java Swing
* JFrame
* JPanel
* JLabel
* MouseAdapter
* ImageIcon

---

## 🎯 Funcionamiento

1. El usuario inicia el juego presionando el botón **Start**.
2. Se inicia automáticamente el cronómetro.
3. Las cartas aparecen boca abajo.
4. El jugador selecciona dos cartas.
5. Si las cartas forman una pareja:

   * Permanecen descubiertas.
   * Ya no pueden volver a seleccionarse.
6. Si las cartas no coinciden:

   * Permanecen visibles durante 1 segundo.
   * Se vuelven a ocultar automáticamente.
7. Cuando se encuentran las 9 parejas:

   * Se detiene el cronómetro.
   * Se muestra un mensaje indicando el tiempo total empleado.

---

## 📊 Lógica de Emparejamiento

El juego utiliza una matriz de 3 filas por 6 columnas para almacenar las cartas.

Los valores:

```java
0 - 8
```

representan las imágenes de animales.

Los valores:

```java
9 - 17
```

representan los nombres de los animales.

Una pareja es válida cuando:

```java
Math.abs(valor1 - valor2) == 9
```

Ejemplo:

```java
0 (dog)
9 (dog_text)
```

---

## ▶️ Ejecución

1. Abrir el proyecto en NetBeans o cualquier IDE compatible con Java.
2. Verificar que todas las imágenes se encuentren en la carpeta:

```text
src/main/resources/imagenes/
```

3. Ejecutar la clase principal:

```java
Juego
```

4. Presionar el botón **Start** para comenzar.

---

## 👤 Autor
**Kendarg Real**  

Proyecto académico desarrollado para fortalecer conceptos de:

* Programación Orientada a Objetos (POO)
* Eventos en Java
* Interfaces gráficas con Swing
* Manejo de arreglos y matrices
* Programación basada en eventos

---

## 📜 Licencia

Proyecto de uso académico y educativo.






