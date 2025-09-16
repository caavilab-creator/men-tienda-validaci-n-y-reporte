/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.tienda_express;

/**
 *
 * @author ADMINISTRATOR
 */
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
public class Tienda_Express 
{
public static void mostrarMenu()
{        
    System.out.println("\n--Bienvenido a la Tienda_Exoress--");
    System.out.println("1.Agega tu producto");
    System.out.println("2.Valor a Pagar");
    System.out.println("3.Salir");
    System.out.println("Selecciona una opción:");
}
public static int leerOpcion(Scanner datos)
{
while (!datos.hasNextInt()) 
{
 // Mejorar el manejo de errores para entradas no numéricas.
  System.out.println("Entrada no válida. Por favor, ingresa un número.");
  datos.next();// Limpia la entrada incorrecta
}
return datos.nextInt();
}
public static void agregarProducto(List<Double>carrito, Scanner datos)
{
System.out.println("Ingrese el precio del producto: ");
// Mejorar el manejo de errores para entradas no numéricas.
  while (!datos.hasNextDouble()) 
 {
  System.out.println("Entrada no válida. Por favor, ingresa un precio numérico.");
  datos.next();
}            
double precio = datos.nextDouble();
carrito.add(precio);
System.out.println("Producto de $ " + String.format("%.2f", precio) + "agregado al carrito.");
}
public static double calcularTotal(List<Double>carrito)
{
double subTotal=0;
for (Double precio:carrito)
{
subTotal += precio;
}
double impuesto = subTotal*0.15;
return subTotal + impuesto;
}
public static void confirmarCompra( String correo,double total, int cantidadProducto)
{
    System.out.println("\n--Reporte de la compra---");
    System.out.println("Correo Electronico del Cliente  "  + correo);
    System.out.println("Cantidad de Producto     "    + cantidadProducto);
    System.out.println("El total a Pagar es $  " + String.format("%.2f",total));
    System.out.println("Gracias");
}
public static void pagar(List<Double>carrito, Scanner datos) 
{
   if (carrito.isEmpty())
       {
          System.out.println("El carrito esta vacio, agrege productos primero,"); 
          return;   
       } 
   double total = calcularTotal(carrito);
   int cantidadProducto = carrito.size();
   System.out.println("Ingrese su correo para el recobo o factura");
   String correo = datos.nextLine();
   confirmarCompra(correo,total,cantidadProducto);
}
    public static void main(String[] args)
    {
     Scanner datos = new Scanner(System.in);
     List<Double>carrito =new ArrayList<>();
     boolean salir = false;
     while (!salir)
     {
      mostrarMenu();
      int opcion = leerOpcion(datos);
      datos.nextLine();
      switch (opcion)
      {
          case 1:
          agregarProducto(carrito,datos);
          break;
          case 2:
          pagar(carrito,datos);
          break;
          case 3:
          System.out.println("Hasta Luego");  
          salir = true;
          break;
          default:
         System.out.println("Opcion no valida, Por favor, Intente nuevamente ");
         break;
      }
     }
       datos.close();
    }
}
