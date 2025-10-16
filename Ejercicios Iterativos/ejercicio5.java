import java.util.Scanner;
public class ejercicio5 {
    public static void main(String[] args) {
        Scanner salchipapa = new Scanner(System.in);

        int cont = 0;
        int negativos = 0;

        while(cont < 100) {
            System.out.println("Dime 100 numeros no nulos: ");
            int num = salchipapa.nextInt();
            
            if(num == 0) {
                System.out.println("0 es el unico numero nulo. Pon otro numero IMBECIL.");
            } else {
                if(num < 0) {
                negativos++;
                }
            }
            cont++;
        }
        if(negativos > 0) {
            System.out.println("Se han detectado " + negativos + "numeros negativos");
        } else {
            System.out.println("No se a detectado ningun numero negativo");
        }
    }
}