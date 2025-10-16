import java.util.Scanner;
public class ejercicio1 {
    public static void main(String[] args) {
        Scanner salchipapa = new Scanner(System.in);

        System.out.print("Dime que edad tienes: ");
        int edad = salchipapa.nextInt();

        if(edad >= 18) {
            System.out.println("Eres mayor de edad.");
        } else if(edad < 0) {
            System.out.println("NO PUEDES TENER MENOS AÑOS QUE 0.");
        } else {
            System.out.println("Eres menor de edad.");
        }
    }
}