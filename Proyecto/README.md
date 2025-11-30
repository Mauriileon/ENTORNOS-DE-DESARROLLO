# Proyecto: Sistema de Gestión de Pedidos

## Resumen del Proyecto

Este proyecto implementa un sistema básico de gestión de pedidos utilizando los principios de la Programación Orientada a Objetos (POO) en Java. El sistema permite registrar clientes, productos (físicos y digitales) y gestionar pedidos, aplicando herencia y relaciones de asociación/agregación entre las clases.

El objetivo principal es demostrar la aplicación de la herencia (`Producto` -> `ProductoFisico`, `ProductoDigital`) y la agregación (`Pedido` contiene `Cliente` y una lista de `Producto`) para calcular el importe total de un pedido, aplicando lógica de negocio específica (descuentos para productos digitales y costes de envío para productos físicos).

## Estructura del Proyecto

El código fuente se encuentra en el directorio `Proyecto/`.

- `Proyecto/Cliente.java`: Clase para registrar la información del cliente.
- `Proyecto/Producto.java`: Clase base **abstracta** para todos los productos.
- `Proyecto/ProductoDigital.java`: Extiende `Producto`. Aplica un descuento del 10% en el precio final.
- `Proyecto/ProductoFisico.java`: Extiende `Producto`. Suma un coste de envío al precio final.
- `Proyecto/Pedido.java`: Gestiona la relación entre un `Cliente` y una lista de `Producto`. Contiene la lógica para calcular el total y mostrar el resumen.
- `Proyecto/Main.java`: Clase principal para la creación de objetos y la prueba del sistema.

## Instrucciones de Ejecución

Para compilar y ejecutar el proyecto, asegúrate de tener instalado el **Java Development Kit (JDK)**.

1.  **Compilar el código:**
    ```bash
    javac -d bin Proyecto/*.java
    ```
    *Nota: Esto creará los archivos `.class` en el directorio `bin/`.*

2.  **Ejecutar la aplicación:**
    ```bash
    java -cp bin Proyecto.Main
    ```

### Ejemplo de Salida

La ejecución de `Main.java` mostrará un resumen de un pedido de prueba, incluyendo el cálculo del precio final para productos digitales (con descuento) y físicos (con coste de envío).

```
--- Cliente Creado ---
...
--- Productos Creados ---
ProductoDigital{..., Precio Final=18.00}
ProductoFisico{..., Precio Final=55.00}
ProductoFisico{..., Precio Final=210.00}
-------------------------
=========================================
          RESUMEN DEL PEDIDO
...
IMPORTE TOTAL DEL PEDIDO: 283.00€
=========================================
```
