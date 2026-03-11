/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package calculadora;

import java.util.Scanner;

/**
 *
 * @author Freyman
 */
public class Calculadora {

    private int contadorOperaciones;

    public Calculadora() {
        this.contadorOperaciones = 0;
        }
    
    public double sumar(double a, double b){
        contadorOperaciones++;
        return a+b;
    }
    
    public double restar(double a, double b){
        contadorOperaciones = 0;
        return a-b;
    }
    
    public int getContadorOperaciones(){
        return contadorOperaciones;
    }
    
    
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        Scanner scanner = new Scanner(System.in);
        Calculadora calc = new Calculadora();
       
        
        int opcion;
        double n1,n2;
        char continuar;
           
       do {
            System.out.println("CALCULADORA");
            System.out.println("1. sumar ");
            System.out.println("2.Restar ");
            System.out.print("Seleccione una opcion: ");
            opcion = scanner.nextInt();

            System.out.print("Ingrese el primer numero: ");
            n1 = scanner.nextDouble();

            System.out.print("Ingrese el segundo numero: ");
            n2 = scanner.nextDouble();
            
                if (opcion == 1) {
                double resultado = calc.sumar(n1, n2);
                System.out.println("Resultado: " + resultado);
            } else if (opcion == 2) {
                double resultado = calc.restar(n1, n2);
                System.out.println("Resultado: " + resultado);
            } else {
                System.out.println("Opcion invalida");
            }

            System.out.print("¿Desea realizar otra operacion? (s/n): ");
            continuar = scanner.next().charAt(0);

        } while (continuar == 's' || continuar == 'S');

        System.out.println("Total de operaciones realizadas: " 
                + calc.getContadorOperaciones());

        scanner.close();
    }
}