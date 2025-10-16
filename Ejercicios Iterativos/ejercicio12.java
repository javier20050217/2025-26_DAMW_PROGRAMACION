import java.util.Scanner;
import java.util.Random;
public class ejercicio12 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random tomate = new Random();

        int aleatorio = tomate.nextInt(100) + 1;
        int num;
        int intentos = 0;

        System.out.println("Adivina el numero del 1 al 100");

        do {
            System.out.print("Dime el numero: ");
            num = sc.nextInt();
            intentos++;

            if (num < aleatorio) {
                System.out.println("Es mas grande");
            } else if (num > aleatorio) {
                System.out.println("Es mas pequeño");
            } else {
                System.out.println("FELICIDADES, ADIVINASTE EL NUMERO");
                System.out.println("Numero de intentos: " + intentos);
                break;
            }
        } while (true);
    }
}