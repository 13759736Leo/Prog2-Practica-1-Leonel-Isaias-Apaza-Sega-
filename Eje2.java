import java.util.Scanner;

// Clase que modela una ecuación cuadrática ax^2 + bx + c = 0
class EcuacionCuadratica {
    private double a, b, c;

    // Constructor: inicializa los coeficientes
    public EcuacionCuadratica(double a, double b, double c) {
        this.a = a;
        this.b = b;
        this.c = c;
    }

    // Método que devuelve el discriminante: D = b^2 - 4ac
    public double getDiscriminante() {
        return b * b - 4 * a * c;
    }

    // Método que devuelve la primera raíz (si existe)
    public double getRaiz1() {
        double D = getDiscriminante();
        if (D >= 0) {
            return (-b + Math.sqrt(D)) / (2 * a);
        }
        return 0;
    }

    // Método que devuelve la segunda raíz (si existe)
    public double getRaiz2() {
        double D = getDiscriminante();
        if (D >= 0) {
            return (-b - Math.sqrt(D)) / (2 * a);
        }
        return 0;
    }
}

// Clase principal que prueba la ecuación cuadrática
public class TestEcuacion {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Pedimos tres veces los valores (como en el ejemplo del examen)
        for (int i = 0; i < 3; i++) {
            System.out.print("Ingrese a, b, c: ");
            double a = sc.nextDouble();
            double b = sc.nextDouble();
            double c = sc.nextDouble();

            // Creamos el objeto ecuación con los valores ingresados
            EcuacionCuadratica eq = new EcuacionCuadratica(a, b, c);
            double D = eq.getDiscriminante();

            // Evaluamos el discriminante y mostramos resultado
            if (D > 0) {
                System.out.println("La ecuación tiene dos raíces " + eq.getRaiz1() + " y " + eq.getRaiz2());
            } else if (D == 0) {
                System.out.println("La ecuación tiene una raíz " + eq.getRaiz1());
            } else {
                System.out.println("La ecuación no tiene raíces reales");
            }
        }

        sc.close();
    }
}
