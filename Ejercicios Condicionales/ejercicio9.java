import java.util.Scanner;
public class ejercicio9 {
    public static void main(String[] args) {
            Scanner salchipapa = new Scanner(System.in);

            int horaActual, minutoActual, SegundoActual, SegundosAgregados, minutosAgregados, horasAgregadas;

            System.out.print("Dime la hora actual: ");
            horaActual = salchipapa.nextInt();
            System.out.print("Dime los minutos actuales: ");
            minutoActual = salchipapa.nextInt();
            System.out.print("Dime los segundos actuales: ");
            SegundoActual = salchipapa.nextInt();
            System.out.print("Dime los segundos a agregar: ");
            SegundosAgregados = salchipapa.nextInt();
            System.out.print("Dime los minutos a agregar: ");
            minutosAgregados = salchipapa.nextInt();
            System.out.print("Dime las horas a agregar: ");
            horasAgregadas = salchipapa.nextInt();

            if(SegundosAgregados >= 60){
                minutosAgregados = minutosAgregados + (SegundosAgregados / 60);
                SegundosAgregados = SegundosAgregados % 60;
            }
    }
}
