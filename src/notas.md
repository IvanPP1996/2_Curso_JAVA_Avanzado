# Strings

## Formateo de texto

```
String nombre = "Carlos";
int edad = 34;

System.out.println(String.format("Soy %s y tengo %d años.", nombre, edad));
```

### **Tabla de formateo**

| Especificador |            Tipo de dato            | Ejemplo                                                                                                 |
| :-----------: | :--------------------------------: | :------------------------------------------------------------------------------------------------------ |
|      %s       | String (o cualquier objeto) Texto. | Convierte cualquier objeto llamando a su método .toString(). "Hola %s" → "Hola Ana"                     |
|      %d       |       byte, short, int, long       | Números enteros (decimales). "Edad: %d" → "Edad: 25"                                                    |
|      %f       |           float, double            | Números decimales (punto flotante). Por defecto muestra 6 decimales. "Precio: %f" → "Precio: 19.990000" |
|      %c       |                char                | Un solo carácter. "Inicial: %c" → "Inicial: A"                                                          |
|      %b       |              boolean               | Valor lógico (true o false)."Activo: %b" → "Activo: true"                                               |
|      %e       |           float, double            | Notación científica. "%e" → "1.500000e+03"                                                              |
|      %n       |             (Ninguno)              | Salto de línea independiente del sistema operativo (mejor que \n).                                      |
|      %%       |             (Ninguno)              | Imprime el símbolo literal de porcentaje (%).                                                           |

## Arrays (Arreglos)

Son de un mismo tipo fijo y tienen un tamaño determinado, se crean con tipos de datos primitivos (int, double, float, etc..).

## ArraysList (Listas)

Son estructuras tambien de un mismo tipo pero no es necesario determinar su longitud y permite hacer diferentes operaciones, se crean con tipos de datos conocidos como objetos.

## Sets

Almacenan datos unicos es decir no permite duplicados de datos y guarda los datos de manera desordenada pero puedo acceder de manera más rápida

## Maps

Estructura de datos que alamcena conjunto de pares con clave y valor (clave: valor) y se guardan sus valores en orden alfabetico
