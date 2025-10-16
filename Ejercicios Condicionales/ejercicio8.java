import java.util.Scanner;
public class ejercicio8 {
    public static void main(String[] args) {
        Scanner salchipapa = new Scanner(System.in);
        
        System.out.print("Dime tu nota: ");
        int x = salchipapa.nextInt();
        
        if(x < 0 || x > 10) {
            System.out.println("Nota incorrecta.");
        } else if(x < 3) {
            System.out.println("Muy deficiente");
        } else if(x < 5) {
            System.out.println("Insuficiente");
        } else if(x < 6) {
            System.out.println("Suficient");
        } else if(x < 7) {
            System.out.println("Bien");
        } else if(x < 9) {
            System.out.println("Notable");
        } else{
            System.out.println("Excelente");
        }
    }
}