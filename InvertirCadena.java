import java.util.Scanner;

public class InvertirCadena {

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);
        String texto, invertido = "";

        System.out.print("Ingrese texto: ");
        texto = entrada.nextLine();

        for(int i = texto.length()-1; i >= 0; i--){
            invertido = invertido + texto.charAt(i);
        }

        System.out.println("Texto invertido: " + invertido);

        entrada.close();
    }
}