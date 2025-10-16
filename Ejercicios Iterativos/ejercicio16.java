import java.util.Scanner;
public class ejercicio16 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Introduce un numero positivo: ");
        int N = sc.nextInt();

        int contador = 0;
        int i = 2;
        System.out.println("Numeros primos entre 1 y " + N + ":");

        while (i <= N) {
            boolean primo = true;

            int divisor = 2;
            while (divisor <= i / 2) {
                if (i % divisor == 0) {
                    primo = false;
                    break;
                }
                divisor++;
            }
            if (primo) {
                System.out.print(i + " ");
                contador++;
            }
            i++;
        }
        System.out.println("\nTotal de numeros primos: " + contador); // \n salto de linea
    }
}