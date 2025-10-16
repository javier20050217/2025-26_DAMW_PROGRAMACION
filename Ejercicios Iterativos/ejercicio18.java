import java.util.Scanner;
public class ejercicio18 {
    public static void main(String[] args) {
        Scanner salchipapa = new Scanner(System.in);

        int cont = 1;
        int import = 0;

        System.out.println("MENU");
        System.out.println("1. Aceite de girasol 3,00€/litro");
        System.out.println("2. Aceite de oliva 10,00€/litro");
        System.out.println("3. Aceite de oliva virgen extra 15,00€/litro");
        System.out.println("4. Salir del programa");
        int producto = salchipapa.nextInt();

        Switch(producto) {
            case 1:
                import = import + (litros * 3);
                break;
        }
    }
}