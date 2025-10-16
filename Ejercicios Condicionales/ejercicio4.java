import java.util.Scanner;
public class ejercicio4 {
    public static void main(String[] args) {
        Scanner salchipapa = new Scanner(System.in);
        
        System.out.print("Dime un numero: ");
        int num = salchipapa.nextInt();

        if(num == 0) {
            System.out.print("El numero es cero");
        } else if(num < 0) {
            System.out.print("El numero es negativo");
        } else {
            System.out.print("El numero es positivo");
        }
    }
}
