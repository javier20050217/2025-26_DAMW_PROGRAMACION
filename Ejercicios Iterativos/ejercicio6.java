import java.util.Scanner;
public class ejercicio6 {
    public static void main(String[] args) {
        Scanner salchipapa = new Scanner(System.in);

        int cont = 0;
        int negativos = 0;
        int positivos = 0;

        while(cont < 100) {
            System.out.println("Dime 100 numeros no nulos: ");
            int num = salchipapa.nextInt();
            
            if(num == 0) {
                System.out.println("0 es el unico numero nulo. Pon otro numero IMBECIL.");
            } else {
                if(num < 0) {
                    negativos++;
                } else {
                    positivos++;
                }
            }
            cont++;
        }
            System.out.println("Positivos: " + positivos);
            System.out.println("Negativos: " + negativos);
    }
}