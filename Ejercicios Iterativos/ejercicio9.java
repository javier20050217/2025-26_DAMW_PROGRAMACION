import java.util.Scanner;
public class ejercicio9 {
    public static void main(String[] args) {
        Scanner salchipapa = new Scanner(System.in);
        
        System.out.print("Dime una nota del 1 al 10 (el programa finaliza cuando pongas -1): ");
        int nota = salchipapa.nextInt();
        int excelente = 0;
        int notable = 0;

        while(nota != -1) {
            if(nota < 0 || nota > 10) {
                System.out.println("ERROR 404. Las notas son del 1 al 10, para finalizar el programa pon -1");
            } else if(nota == 10) {
                System.out.println("Excelente");
                excelente++;
            } else if(nota >= 5) {
                System.out.println("Aprobado notable");
                excelente++;
            } else {
                System.out.println("Suspendido");
            }
            System.out.print("Dime otra nota: ");
            nota = salchipapa.nextInt();
            }
            System.out.println("Hay un total de aprobados de " + notable + " de estos la cantidad que saco un 10 son " + excelente);
        }
    }