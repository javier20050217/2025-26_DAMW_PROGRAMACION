import java.util.Scanner;
public class ejercicio12{
    public static void main(String[] args) {
        Scanner salchipapa = new Scanner(System.in);
        
        String color, rojo, amarillo, verde;
        
        System.out.print("Dime el color del semaforo: ");
        color = salchipapa.nextLine();
        
        rojo = "Rojo";
        amarillo = "Amarillo";
        verde = "Verde";

        if(color == rojo){
            System.out.printf("ESPERAAAAAA, esta en %s", rojo);
        } else if (color == amarillo){
            System.out.printf("CORRE PERRA, CORREEEE, que esta en %s", amarillo);
        } else if (color == verde){
            System.out.printf("Puedes pasar, que esta en %s", verde);
        } else {
            System.out.print("Color no valido");
        }
    }
}   