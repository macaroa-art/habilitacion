import java.util.Scanner;

public class FlujoCajaRestaurante {

    static Scanner sc = new Scanner(System.in);

    static double baseInicial;
    static double saldo;
    static double totalIngresos = 0;
    static double totalEgresos = 0;

    static int totalOperaciones = 0;
    static int cantidadIngresos = 0;
    static int cantidadEgresos = 0;

    public static void registrarIngreso() {

        System.out.print("Ingrese el valor del ingreso: ");
        double ingreso = sc.nextDouble();

        saldo += ingreso;
        totalIngresos += ingreso;

        cantidadIngresos++;
        totalOperaciones++;

        System.out.println("Saldo actual: $" + saldo);
    }

    public static void registrarEgreso() {

        System.out.print("Ingrese el valor del egreso: ");
        double egreso = sc.nextDouble();

        saldo -= egreso;
        totalEgresos += egreso;

        cantidadEgresos++;
        totalOperaciones++;

        System.out.println("Saldo actual: $" + saldo);
    }

    public static void verificarAlerta() {

        if (saldo <= baseInicial * 0.15) {
            System.out.println("ALERTA: El saldo es menor o igual al 15% de la base inicial.");
        }

    }

    public static void mostrarReporteFinal() {

        System.out.println("\n===== CIERRE DE CAJA =====");
        System.out.println("Saldo final: $" + saldo);
        System.out.println("Total ingresos: $" + totalIngresos);
        System.out.println("Total egresos: $" + totalEgresos);
        System.out.println("Total operaciones: " + totalOperaciones);
        System.out.println("Cantidad de ingresos: " + cantidadIngresos);
        System.out.println("Cantidad de egresos: " + cantidadEgresos);

    }

    public static void main(String[] args) {

        System.out.print("Ingrese la base inicial de dinero: ");
        baseInicial = sc.nextDouble();

        saldo = baseInicial;

        int opcion;

        do {

            System.out.println("\n--- MENU ---");
            System.out.println("1. Registrar ingreso");
            System.out.println("2. Registrar egreso");
            System.out.println("3. Cerrar caja");
            System.out.print("Seleccione una opcion: ");

            opcion = sc.nextInt();

            switch (opcion) {

                case 1:
                    registrarIngreso();
                    verificarAlerta();
                    break;

                case 2:
                    registrarEgreso();
                    verificarAlerta();
                    break;

                case 3:
                    mostrarReporteFinal();
                    break;

                default:
                    System.out.println("Opcion no valida");

            }

        } while (opcion != 3);

    }
}