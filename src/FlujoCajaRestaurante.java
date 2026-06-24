import java.util.Scanner;

public class FlujoCajaRestaurante {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double baseInicial;
        double saldo;
        double totalIngresos = 0;
        double totalEgresos = 0;

        int operaciones = 0;
        int cantidadIngresos = 0;
        int cantidadEgresos = 0;

        System.out.print("Ingrese la base inicial de dinero: ");
        baseInicial = sc.nextDouble();

        saldo = baseInicial;

        int opcion = 0;

        while (opcion != 3) {

            System.out.println("\n--- MENU ---");
            System.out.println("1. Registrar ingreso");
            System.out.println("2. Registrar egreso");
            System.out.println("3. Cerrar caja");
            System.out.print("Seleccione una opcion: ");
            opcion = sc.nextInt();

            if (opcion == 1) {

                System.out.print("Valor del ingreso: ");
                double ingreso = sc.nextDouble();

                saldo = saldo + ingreso;
                totalIngresos = totalIngresos + ingreso;

                operaciones++;
                cantidadIngresos++;

                System.out.println("Saldo actual: $" + saldo);

            } else if (opcion == 2) {

                System.out.print("Valor del egreso: ");
                double egreso = sc.nextDouble();

                saldo = saldo - egreso;
                totalEgresos = totalEgresos + egreso;

                operaciones++;
                cantidadEgresos++;

                System.out.println("Saldo actual: $" + saldo);
            }

            if (saldo <= (baseInicial * 0.15)) {
                System.out.println("ALERTA: El saldo es menor o igual al 15% de la base inicial.");
            }
        }

        System.out.println("\n===== CIERRE DE CAJA =====");
        System.out.println("Saldo final: $" + saldo);
        System.out.println("Total ingresos: $" + totalIngresos);
        System.out.println("Total egresos: $" + totalEgresos);
        System.out.println("Total operaciones: " + operaciones);
        System.out.println("Cantidad de ingresos: " + cantidadIngresos);
        System.out.println("Cantidad de egresos: " + cantidadEgresos);

        sc.close();
    }
}