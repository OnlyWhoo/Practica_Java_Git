import java.util.Scanner;

public class VocalesConsonantes {

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        System.out.print("Ingrese una palabra: ");
        String palabra = entrada.nextLine().toLowerCase(); // convierte a minusculas

        int vocales = 0;
        int consonantes = 0;
        char letra;

        for(int i = 0; i < palabra.length(); i++){

            letra = palabra.charAt(i);

            if(letra=='a'||letra=='e'||letra=='i'||letra=='o'||letra=='u'){
                vocales++;
            }
            else if(letra>='a' && letra<='z'){ // solo letras, ignora espacios
                consonantes++;
            }
        }

        System.out.println("Vocales: " + vocales);
        System.out.println("Consonantes: " + consonantes);

        entrada.close();
    }
}