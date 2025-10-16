import java.util.Scanner;
public class ejercicio4 {
    public static void main(String[] args) {
        Scanner salchipapa = new Scanner(System.in);

        System.out.print("Dime un numero positivo: ");
        int N = salchipapa.nextInt();
        int factorial = 1;

        if(N <= 0) {
            System.out.print("ERROR 404. PON UN NUMERO SUPERIOR A 0");
        }
        while(N > 1) {
            factorial = factorial * N;
            N = N - 1;
        }
        System.out.println("El factorial es: " + factorial);
    }
}