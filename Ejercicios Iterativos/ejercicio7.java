import java.util.Scanner;
public class ejercicio7 {
    public static void main(String[] args) {
        Scanner salchipapa = new Scanner(System.in);
        System.out.print("Dime cualquier numero y yo te dire al final cuantos numeros me dijiste, una vez pongas el 0 el bucle finaliza: ");
        
        int num = salchipapa.nextInt();
        int cont = 0;
        int positivos = 0;
        int negativos = 0;

        while(num != 0) {
            if(num > 0) {
                positivos++;
            } else {
                negativos++;
            }
            cont++;
            System.out.print("Dime otro numero: ");
            num = salchipapa.nextInt();
        }
        System.out.println("Eh leido un total de: " + cont);
        System.out.println("positivos: " + positivos);
        System.out.println("negativos: " + negativos);
    }
}