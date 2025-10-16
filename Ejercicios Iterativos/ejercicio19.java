import java.util.Scanner;
public class ejercicio19 {
    public static void main(String[] args) {
        Scanner salchipapa = new Scanner(System.in);

        System.out.println("Dime tu nombre");
        String nom = salchipapa.next();

        System.out.println("Dime tu edad");
        int edad = salchipapa.nextInt();

        while (edad < 1 || edad > 100) {
            System.out.println("ERROR, NO PUEDES TENER MENOS DE 1 AÑO O MAS DE 100 AÑOS");
            System.out.println("Dime tu edad");
            edad = salchipapa.nextInt();
        }
        System.out.println("Te llamas " + nom + " y tienes " + edad);
    }
}