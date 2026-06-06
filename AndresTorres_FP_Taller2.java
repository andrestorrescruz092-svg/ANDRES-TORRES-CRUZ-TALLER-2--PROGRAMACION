import java.util.Scanner;

public class AndresTorres_FP_Taller2 {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        int DA = 120;
        boolean continuar = true;

        System.out.println("=================================================");
        System.out.println("      SISTEMA DE RESERVA DE VUELOS");
        System.out.println("=================================================");

        while (continuar && DA > 0) {

            System.out.print("\nIngrese nombre del pasajero: ");
            String NP = teclado.nextLine();

            System.out.println("\nSeleccione tipo de boleto:");
            System.out.println("1. Turista");
            System.out.println("2. Ejecutiva");
            System.out.print("Opción: ");
            int CB = teclado.nextInt();

            System.out.print("Ingrese horas restantes para el vuelo: ");
            int TH = teclado.nextInt();

            if (TH >= 12) {

                if (DA > 0) {

                    String RT;

                    if (CB == 1) {
                        RT = "Guayaquil - Cuenca";
                    } else if (CB == 2) {
                        RT = "Guayaquil - Panamá";
                    } else {
                        System.out.println("\n[ERROR] Tipo de boleto no válido.");
                        teclado.nextLine();
                        continue;
                    }

                    System.out.print("Ingrese cantidad de maletas: ");
                    int ME = teclado.nextInt();

                    System.out.print("Ingrese peso del equipaje (kg): ");
                    double PK = teclado.nextDouble();

                    if (ME <= 3 && PK <= 25) {

                        DA--;

                        System.out.println("\n-----------------------------------------");
                        System.out.println("RESERVA REALIZADA CORRECTAMENTE");
                        System.out.println("Pasajero: " + NP);
                        System.out.println("Ruta: " + RT);
                        System.out.println("Cantidad de maletas: " + ME);
                        System.out.println("Peso del equipaje: " + PK + " kg");
                        System.out.println("Asientos disponibles: " + DA);
                        System.out.println("-----------------------------------------");

                    } else {

                        System.out.println("\n[ERROR] Equipaje excedido.");
                    }

                } else {

                    System.out.println("\n[ERROR] No existen asientos disponibles.");
                }

            } else {

                System.out.println("\n[ERROR] Reserva fuera del tiempo permitido.");
            }

            teclado.nextLine();

            System.out.print("\n¿Desea registrar otra reserva? (S/N): ");
            String respuesta = teclado.nextLine();

            if (respuesta.equalsIgnoreCase("N")) {
                continuar = false;
            }
        }

        System.out.println("\n=================================================");
        System.out.println("Programa finalizado.");
        System.out.println("=================================================");

        teclado.close();
    }
}
