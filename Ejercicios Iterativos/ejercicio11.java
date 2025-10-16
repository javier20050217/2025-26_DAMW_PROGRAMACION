import java.util.Scanner;
public class ejercicio11 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Introduce la base(A): ");
        int A = sc.nextInt();

        System.out.print("Introduce el exponente(B): ");
        int B = sc.nextInt();

        int resultado = 1;
        int i = 1;

        while (i <= B) {
            resultado = resultado * A;
            i++;
        }

        System.out.println(A + " elevado a " + B + " es " + resultado);
    }
}