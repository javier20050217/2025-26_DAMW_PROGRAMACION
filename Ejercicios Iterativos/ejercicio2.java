import java.util.Scanner;
public class ejercicio2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Dime un numero natural: ");
        int N = sc.nextInt();
        int cont = 2;

        while(N > 0) {
            if(cont < N) {
                System.out.println(cont + "");
                cont += 2;
            }
        }
    }
}
