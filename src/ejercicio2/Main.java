package ejercicio2;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        final int MAX = 5; // Espacio disponible en el arreglo
        RegistroIP[] sistemaSeguridad = new RegistroIP[MAX];

        int indiceActual = 0;
        int intentosFallidos = 0;
        int opcion;

        System.out.println("=== SISTEMA DE SEGURIDAD - EJERCICIO 2 ===");

        do {
            System.out.println("\nMENÚ PRINCIPAL:");
            System.out.println("1. Registrar nueva IP (1 por 1)");
            System.out.println("2. Consultar IP específica (por índice)");
            System.out.println("3. Ver reporte completo y fallidos");
            System.out.println("4. Salir");
            System.out.print("Seleccione una opción: ");
            opcion = Integer.parseInt(sc.nextLine());

            switch (opcion) {
                case 1:
                    // Ingresa datos mientras exista espacio disponible
                    if (indiceActual < MAX) {
                        System.out.print("Ingrese Dirección IP: ");
                        String ip = sc.nextLine();
                        System.out.print("Ingrese Hora de Acceso (ej. 14:30): ");
                        String hora = sc.nextLine();
                        System.out.print("¿Acceso permitido? (true/false): ");
                        boolean esPermitida = Boolean.parseBoolean(sc.nextLine());

                        // Crear objeto y guardarlo en el arreglo
                        sistemaSeguridad[indiceActual] = new RegistroIP(ip, hora, esPermitida);

                        // Conteo de intentos fallidos
                        if (!esPermitida) {
                            intentosFallidos++;
                        }

                        indiceActual++;
                        System.out.println("Registro guardado exitosamente.");
                    } else {
                        System.out.println("ALERTA: No hay más espacio disponible en el arreglo.");
                    }
                    break;

                case 2:
                    // Solicita índice específico para realizar la operación
                    if (indiceActual == 0) {
                        System.out.println("No hay datos registrados aún.");
                    } else {
                        System.out.print("Ingrese el índice a consultar (0 al " + (indiceActual - 1) + "): ");
                        int idx = Integer.parseInt(sc.nextLine());

                        if (idx >= 0 && idx < indiceActual) {
                            System.out.println("Detalle del elemento solicitado:");
                            sistemaSeguridad[idx].mostrarEstado();
                        } else {
                            System.out.println("Índice fuera de rango.");
                        }
                    }
                    break;

                case 3:
                    // Mostrar reporte completo usando ciclos for
                    System.out.println("\n--- REPORTE DE ACCESOS ---");
                    for (int i = 0; i < indiceActual; i++) {
                        sistemaSeguridad[i].mostrarEstado();
                    }
                    System.out.println("CANTIDAD DE INTENTOS FALLIDOS: " + intentosFallidos);
                    break;
            }
        } while (opcion != 4);

        System.out.println("Cerrando sistema de seguridad. ¡Hasta luego!");
    }
}