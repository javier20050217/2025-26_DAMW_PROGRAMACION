import java.util.Scanner;
public class ejercicio3 {
    public static void main(String[] args) {
        Scanner salchipapa = new Scanner(System.in);

        System.out.print("Dime un numero natural: ");
        int N = salchipapa.nextInt();
        int cont = 1;

        if(N <= 0) {
            System.out.println("ERROR 404. PON UN NUMERO SUPERIOR A 0");
        }
        while(cont < N) {
            if(cont % 2 == 0) {
                System.out.println(cont + " ");
            }
        cont++;
        }
    }
}