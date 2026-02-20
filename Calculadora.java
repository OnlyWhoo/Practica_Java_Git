import java.util.Scanner;

public class Calculadora {

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        double n1, n2, resultado = 0;
        int opcion;

        System.out.println("=== CALCULADORA ===");

        System.out.print("Ingrese numero 1: ");
        n1 = entrada.nextDouble();

        System.out.print("Ingrese numero 2: ");
        n2 = entrada.nextDouble();

        System.out.println("1. Suma");
        System.out.println("2. Resta");
        System.out.println("3. Multiplicacion");
        System.out.println("4. Division");
        System.out.print("Opcion: ");
        opcion = entrada.nextInt();

        switch(opcion){

            case 1:
                resultado = n1 + n2;
                break;

            case 2:
                resultado = n1 - n2;
                break;

            case 3:
                resultado = n1 * n2;
                break;

            case 4:
                if(n2 != 0){
                    resultado = n1 / n2;
                }else{
                    System.out.println("No se puede dividir por cero");
                    return;
                }
                break;

            default:
                System.out.println("Opcion invalida");
                return;
        }

        System.out.println("Resultado: " + resultado);
        entrada.close();
    }
} 

