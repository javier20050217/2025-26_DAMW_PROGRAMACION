import java.util.Scanner;
public class ejercicio1 {
    public static void main(String[] args) {
    Scanner salchipapa = new Scanner(System.in);

    System.out.print("Dime un numero natural: ");
    int N = salchipapa.nextInt();
    int num = 1;

    if(N<=0) {
        System.out.println("ERROR 404. INTRODUCE UN NUMERO SUPERIOR A 0");
    } else {
        System.out.println("Los " + N + " primeros numeros naturales son: ");
    }

    while(num <=N) {
        System.out.print(num + " ");
        num++;
    }
    }
}
