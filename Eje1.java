import java.util.Scanner;

class EcuacionLineal {
    private double a, b, c, d, e, f;

    // Constructor
    public EcuacionLineal(double a, double b, double c, double d, double e, double f) {
        this.a = a;
        this.b = b;
        this.c = c;
        this.d = d;
        this.e = e;
        this.f = f;
    }

    // Verifica si el sistema tiene solución (determinante != 0)
    public boolean tieneSolucion() {
        return (a * d - b * c) != 0;
    }

    // Retorna el valor de X
    public double getX() {
        return (e * d - b * f) / (a * d - b * c);
    }

    // Retorna el valor de Y
    public double getY() {
        return (a * f - e * c) / (a * d - b * c);
    }
}

public class TestEcuacionLineal {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Ejecuta dos ejemplos como en el enunciado
        for (int i = 0; i < 2; i++) {
            System.out.print("Ingrese a, b, c, d, e, f: ");
            double a = sc.nextDouble();
            double b = sc.nextDouble();
            double c = sc.nextDouble();
            double d = sc.nextDouble();
            double e = sc.nextDouble();
            double f = sc.nextDouble();

            EcuacionLineal eq = new EcuacionLineal(a, b, c, d, e, f);

            if (eq.tieneSolucion()) {
                System.out.println("x = " + eq.getX() + ", y = " + eq.getY());
            } else {
                System.out.println("La ecuación no tiene solución");
            }
        }

        sc.close();
    }
}
