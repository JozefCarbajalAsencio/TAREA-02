/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package javaapplication25;

import java.util.Scanner;


public class JavaApplication24 {

    
    public static void main(String[] args) {
  Scanner lector = new Scanner(System.in);
  int numero = 1;
  String respuesta;
  while (numero>=1 && numero<=100){
  System.out.println("Ingresa un numero");
  numero=lector.nextInt();
  lector.nextLine();
  
          if(numero>=1 && numero<=100){
              System.out.println("Desea continuat presiona si o no");
              respuesta=lector.nextLine().toUpperCase();
              
              if(respuesta.equalsIgnoreCase("NO")){
              break;
              
              
          }
             
              
          }
              
              
          }
    }
    
}
