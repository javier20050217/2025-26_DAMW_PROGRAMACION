public class ejercicio15 {
    public static void main(String[] args) {
        System.out.println("Tablas de multiplicar del 1 al 9");

        int tabla = 1;

        while(tabla <= 9) {
            System.out.println("---Tabla del " + tabla + "---");
            int multiplicador = 1;

            while(multiplicador <= 10) {
                int resultado = tabla * multiplicador;
                System.out.println(tabla + " x " + multiplicador + " = " + resultado);
                multiplicador++;
            }
            
            System.out.println();
            tabla++;
        }
    }
}