import java.util.Scanner;
public class ejercicio2 {
    public static void main(String[] args) {
        Scanner salchipapa = new Scanner(System.in);
        System.out.println("Dime dos numeros");
        
        System.out.println("Dime el primer numero: ");
        double num1 = salchipapa.nextInt();

        System.out.println("Dime el segundo numero: ");
        double num2 = salchipapa.nextInt();

        double suma = num1 + num2;
        double resta = num1 - num2;
        double multiplicacion = num1 * num2;

        if(num2 == 0){            
            System.out.println("Los resultados son: ");
            System.out.printf("Suma: %.2f\n", suma);
            System.out.printf("Resta: %.2f\n", resta);
            System.out.printf("Multiplicación: %.2f\n", multiplicacion);
            System.out.printf("No se puede dividir entre 0.");
        }
        else {
            double division = num1 / num2;
            System.out.println("Los resultados son: ");
            System.out.printf("Suma: %.2f\n", suma);
            System.out.printf("Resta: %.2f\n", resta);
            System.out.printf("Multiplicación: %.2f\n", multiplicacion);
            System.out.printf("División: %.2f", division);
        }
    }
}