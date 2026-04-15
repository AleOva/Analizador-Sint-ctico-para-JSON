# Analizador Sintáctico JSON (JFlex + CUP) 🚀

Este proyecto consiste en el desarrollo de un **compilador/analizador sintáctico** para el formato de intercambio de datos **JSON**. Utiliza herramientas de grado industrial para el procesamiento de lenguajes en el ecosistema Java.

## 📋 Características Técnicas
* **Análisis Léxico:** Implementado con [JFlex](https://jflex.de/).
* **Análisis Sintáctico:** Implementado con [CUP](http://www2.cs.tum.edu/projects/cup/).
* **Gramática:** Definición recursiva por la izquierda, sin ambigüedades.
* **Visualización:** Generación de Árbol de Análisis Sintáctico (AST) en formato DOT para [Graphviz](https://graphviz.org/).

## 📂 Estructura del Proyecto
* `/src`: Archivos fuente `.java`, `.jflex` y `.cup`.
* `/lib`: Librerías externas (`java-cup-11b.jar`).
* `entrada.json`: Archivo de prueba con la estructura JSON a analizar.
* `arbol.dot`: Salida generada para graficar el árbol.

## 🚀 Instrucciones de Ejecución

### Requisitos
* Java JDK 21 o superior.
* Librería CUP en el classpath.

### Compilación y Ejecución (Terminal)
1. **Generar Lexer y Parser:**
   ```bash
   java -jar lib/jflex-full-1.9.1.jar src/Lexer.jflex
   java -jar lib/java-cup-11b.jar -parser parser -symbols sym src/Parser.cup
COMPILAR
javac -d . -cp "lib/java-cup-11b.jar;src" src/*.java

EJECUTAR
java -cp "lib/java-cup-11b.jar;." Main

LESBIA ALEJANDRA OVALLE RODRÍGUEZ
UNIVERSIDAD DA VINCI

  
