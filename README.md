# -_listas_numericas_java_21-- :
ListasNuméricas - Java 21:

<img width="1254" height="1254" alt="image" src="https://github.com/user-attachments/assets/20b30280-bb2f-453b-b83c-097ff1d9c3f2" />   

<img width="1275" height="1079" alt="image" src="https://github.com/user-attachments/assets/fc1f546a-69e5-4a81-897e-74077ed6a3a0" />    
```

Programa de consola desarrollado en Java 21 para crear e imprimir
tres listas de números:
1. Una lista de 10 números enteros (Integer).
2. Una lista de 10 números decimales de tipo Float.
3. Una lista de 10 números decimales de tipo Double.

Se utiliza ArrayList para almacenar los elementos y ciclos for-each
para imprimirlos.

1. Requisitos
- IntelliJ IDEA Community o Ultimate.
- JDK 21.
- No requiere dependencias externas ni conexión a una base de datos.

2. Estructura del proyecto
ListasNumericas/
├── src/
│   └── main/
│       └── java/
│           └── com/
│               └── ejemplo/
│                   └── listas/
│                       └── com.ejemplo.listas.Main.java
├── README.md
└── .gitignore

Si creas el proyecto como una aplicación Java sencilla en IntelliJ
IDEA, puedes crear el paquete com.ejemplo.listas dentro de src y
agregar allí com.ejemplo.listas.Main.java.

3. Código completo
Archivo: src/main/java/com/ejemplo/listas/com.ejemplo.listas.Main.java
package com.ejemplo.listas;

import java.util.ArrayList;
import java.util.List;

public class com.ejemplo.listas.Main {

    public static void main(String[] args) {

        // =====================================
        // 1. LISTA DE 10 NUMEROS ENTEROS
        // =====================================

        List<Integer> listaEnteros = new ArrayList<>();

        listaEnteros.add(10);
        listaEnteros.add(20);
        listaEnteros.add(30);
        listaEnteros.add(40);
        listaEnteros.add(50);
        listaEnteros.add(60);
        listaEnteros.add(70);
        listaEnteros.add(80);
        listaEnteros.add(90);
        listaEnteros.add(100);

        // =====================================
        // 2. LISTA DE 10 NUMEROS DECIMALES FLOAT
        // =====================================

        List<Float> listaDecimales = new ArrayList<>();

        listaDecimales.add(1.5f);
        listaDecimales.add(2.5f);
        listaDecimales.add(3.5f);
        listaDecimales.add(4.5f);
        listaDecimales.add(5.5f);
        listaDecimales.add(6.5f);
        listaDecimales.add(7.5f);
        listaDecimales.add(8.5f);
        listaDecimales.add(9.5f);
        listaDecimales.add(10.5f);

        // =====================================
        // 3. LISTA DE 10 NUMEROS DOUBLE
        // =====================================

        List<Double> listaDobles = new ArrayList<>();

        listaDobles.add(1.123456);
        listaDobles.add(2.234567);
        listaDobles.add(3.345678);
        listaDobles.add(4.456789);
        listaDobles.add(5.567891);
        listaDobles.add(6.678912);
        listaDobles.add(7.789123);
        listaDobles.add(8.891234);
        listaDobles.add(9.912345);
        listaDobles.add(10.123456);

        // =====================================
        // IMPRESION DE LAS TRES LISTAS
        // =====================================

        System.out.println("==================================");
        System.out.println("       PROGRAMA DE LISTAS JAVA");
        System.out.println("==================================");

        System.out.println("\n1. LISTA DE NUMEROS ENTEROS");
        System.out.println("----------------------------------");

        for (Integer numero : listaEnteros) {
            System.out.println(numero);
        }

        System.out.println("\n2. LISTA DE NUMEROS DECIMALES (FLOAT)");
        System.out.println("----------------------------------");

        for (Float numero : listaDecimales) {
            System.out.println(numero);
        }

        System.out.println("\n3. LISTA DE NUMEROS DOBLES (DOUBLE)");
        System.out.println("----------------------------------");

        for (Double numero : listaDobles) {
            System.out.println(numero);
        }

        System.out.println("\n==================================");
        System.out.println("       FIN DEL PROGRAMA");
        System.out.println("==================================");
    }
}

4. Ejecución en IntelliJ IDEA
  1. Abre IntelliJ IDEA.
  2. Selecciona New Project.
  3. Escribe ListasNumericas como nombre del proyecto.
  4. Selecciona Java y configura el JDK 21.
  5. Crea el paquete com.ejemplo.listas.
  6. Dentro del paquete, crea la clase com.ejemplo.listas.Main.
  7. Copia el código completo de la sección anterior.
  8. Haz clic derecho sobre com.ejemplo.listas.Main.java y selecciona Run
     'com.ejemplo.listas.Main.main()'.

5. Resultado esperado en consola
==================================
       PROGRAMA DE LISTAS JAVA
==================================

1. LISTA DE NUMEROS ENTEROS
----------------------------------
10
20
30
40
50
60
70
80
90
100

2. LISTA DE NUMEROS DECIMALES (FLOAT)
----------------------------------
1.5
2.5
3.5
4.5
5.5
6.5
7.5
8.5
9.5
10.5

3. LISTA DE NUMEROS DOBLES (DOUBLE)
----------------------------------
1.123456
2.234567
3.345678
4.456789
5.567891
6.678912
7.789123
8.891234
9.912345
10.123456

==================================
       FIN DEL PROGRAMA
==================================

6. Diferencias entre los tipos de datos
  Tipo        Descripción                                Tamaño
  Integer   Números enteros                           32 bits
Float     Números decimales de precisión simple     32 bits
Double    Números decimales de doble precisión      64 bits
  - Integer es la clase envolvente del tipo primitivo int.
  - Float es la clase envolvente de float. Los literales float
    llevan el sufijo f, por ejemplo: 1.5f.
  - Double es la clase envolvente de double. Los literales decimales
    son double por defecto.

7. Archivo .gitignore
  Si deseas subir el proyecto a GitHub, puedes crear un archivo
  .gitignore con este contenido:
# IntelliJ IDEA
.idea/
*.iml

# Compilados
out/
target/
build/

# Sistema operativo
.DS_Store
Thumbs.db

8. Conceptos de Java utilizados
- List: interfaz de Java para representar colecciones ordenadas.
- ArrayList: implementación de List que permite almacenar
  elementos dinámicamente.
- Integer, Float y Double: clases envolventes para almacenar
  valores numéricos.
- add(): método para agregar elementos a una lista.
- for-each: estructura para recorrer e imprimir los elementos de
  una colección.

9. Autor y tecnologías
- Lenguaje: Java.
- Versión: JDK 21.
- IDE: IntelliJ IDEA.
- Tipo de aplicación: Consola.
- Colecciones: ArrayList.
Proyecto educativo: ejemplo práctico del uso de listas y tipos de
datos numéricos en Java .
:. . / .  
