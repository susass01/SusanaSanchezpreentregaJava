package src.main;

import src.service.ArticuloService;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        ArticuloService service = new ArticuloService();
        Scanner scanner = new Scanner(System.in);
        int opcion = 0;

        do {
            System.out.println("\n=== MENÚ PRINCIPAL ===");
            System.out.println("1. Crear artículo");
            System.out.println("2. Listar artículos");
            System.out.println("3. Modificar artículo");
            System.out.println("4. Eliminar artículo");
            System.out.println("5. Salir");
            System.out.print("Seleccione una opción: ");

            try {
                opcion = scanner.nextInt();
                switch (opcion) {
                    case 1 -> service.crear();
                    case 2 -> service.listar();
                    case 3 -> service.modificar();
                    case 4 -> service.eliminar();
                    case 5 -> System.out.println("👋 Saliendo del sistema...");
                    default -> System.out.println("❌ Opción inválida.");
                }
            } catch (InputMismatchException e) {
                System.out.println("❌ Debe ingresar un número válido.");
                scanner.nextLine(); // limpiar buffer
            }
        } while (opcion != 5);

        scanner.close();
        System.out.println("Programa finalizado.");
    }
}