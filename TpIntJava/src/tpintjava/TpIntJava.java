
package tpintjava;

import java.util.Scanner;

/**
 *
 * @author lauta
 */
public class TpIntJava {


    
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
  //2
    System.out.println("Ejercicio 2");

  System.out.println("Hola,Java!");
  
   //3
  System.out.println("Ejercicio 3");
  String nombreEj3 = "Lautaro";
  int edad = 26;
  double altura = 1.75;
  boolean estudiante = true;
  System.out.println("Nombre:" + nombreEj3);
  System.out.println("Edad:" + edad);
  System.out.println("Altura:" + altura);
  System.out.println("Estudiante:" + estudiante);
  
  //4
    System.out.println("Ejercicio 4");
    String nombreEj4;
    int edadEj4;
    System.out.println("Dime como te llamas:");
    nombreEj4 = input.nextLine();
    System.out.println("Que edad tienes?:");
    edadEj4 = Integer.parseInt(input.nextLine());
    System.out.println("Hola "+nombreEj4+" ,asi que tienes "+edad+" anios?");
    
    //5
   System.out.println("Ejercicio 5");
   int num1;
   int num2;
   
   System.out.println("Primer Numero");
   num1 = input.nextInt();
   System.out.println("Segundo Numero");
   num2 = input.nextInt();
   System.out.println("La suma de num1 + num2 es:"+(num1+num2));
   System.out.println("La resta de num1 - num2 es:"+(num1-num2));
   System.out.println("La multiplicacion de num1 * num2 es:"+(num1*num2));
   System.out.println("La division de num1 / num2 es:"+(num1/num2));
   
  //6 
  System.out.println("Ejercicio 6");
  System.out.println("Nombre:Lautaro\nEdad:26 Anios\nDireccion:\"calle falsa 123\"");
  
  //7
  System.out.println("Ejercicio 7 esta comentado leer desde el codigo");
  
  /*
int x = 10; // Línea 1
x = x + 5; // Línea 2
System.out.println(x); // Línea 3

RESPUESTA:
Línea 1: int x = 10; → Es una instrucción
x = x + 5; → Es una instrucción
System.out.println(x); → Es una instrucción

Todas las líneas del código son instrucciones porque
cada una representa una acción completa que Java puede ejecutar de principio a fin.
Aunque contienen expresiones (partes que generan valores, como 10, x + 5 o x),
lo que el compilador interpreta y ejecuta es la acción completa:
declarar y asignar una variable, asignar un nuevo valor o llamar a un método.

En resumen, las expresiones viven dentro de las instrucciones,
pero no todas las expresiones son instrucciones por sí solas.
*/

  //8
  System.out.println("Ejercicio 8");
  int num1Ej8;
  int num2Ej8;
  System.out.println("Ingrese num1:");
  num1Ej8 = input.nextInt();
  System.out.println("Ingrese num2:");
  num2Ej8 = input.nextInt();
  int divisionEntera = num1Ej8/num2Ej8;
  double divisionDecimal = (double) num1Ej8/num2Ej8;
  
  System.out.println("Resultado division entera: " + divisionEntera);
  System.out.println("Resultado division decimal: " + divisionDecimal);
  
        
 //9
 System.out.println("Ejercicio 9 esta comentado leer desde el codigo");
 /*
 
Scanner input = new Scanner(System.in);
System.out.print("Ingresa tu nombre: ");
//String nombre = scanner.nextInt(); // ERROR el error es que estamos usando el metodo netxInt() Cuando necesitamos Usar netxLine()
//Queriamos leer el nombre del usuario, que es texto (un String).
//Pero usamos scanner.nextInt(), que sirve para leer números enteros, no texto.
//Lo corregimos cambiando scanner.nextInt() por scanner.nextLine().
String nombre = Scanner.nextLine(); 


System.out.println("Hola, " + nombre);*/
  
}
    
    
    
    
}