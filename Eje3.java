public import java.util.Scanner;

public class EstadisticaModular {

    // Calcula el promedio
    public static double promedio(double[] valores) {
        double suma = 0;
        for (double v : valores) suma += v;
        return suma / valores.length;
    }

    // Calcula la desviación estándar
    public static double desviacion(double[] valores) {
        double prom = promedio(valores);
        double suma = 0;
        for (double v : valores) suma += Math.pow(v - prom, 2);
        return Math.sqrt(suma / (valores.length - 1));
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double[] numeros = new double[10];

        System.out.println("Ingrese 10 números:");
        for (int i = 0; i < 10; i++) {
            numeros[i] = sc.nextDouble();
        }

        System.out.printf("El promedio es %.2f%n", promedio(numeros));
        System.out.printf("La desviación estándar es %.5f%n", desviacion(numeros));

        sc.close();
    }
}
 {
    
}
