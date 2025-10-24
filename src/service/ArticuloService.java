package src.service;

import src.model.Producto;
import src.model.ICrud;
import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

public class ArticuloService implements ICrud {
    private ArrayList<Producto> lista = new ArrayList<>();

    @SuppressWarnings("resource")
    private Scanner scanner = new Scanner(System.in);

    @Override
    public void crear() {
        try {
            System.out.print("Ingrese ID: ");
            int id = scanner.nextInt();
            scanner.nextLine();

            for (Producto p : lista) {
                if (p.getId() == id) {
                    System.out.println("❌ Ya existe un artículo con ese ID.");
                    return;
                }
            }

            System.out.print("Ingrese descripción: ");
            String desc = scanner.nextLine();

            System.out.print("Ingrese precio: ");
            double precio = scanner.nextDouble();

            if (precio < 0) {
                System.out.println("❌ El precio no puede ser negativo.");
                return;
            }

            lista.add(new Producto(id, desc, precio));
            System.out.println("✅ Artículo agregado correctamente.");
        } catch (InputMismatchException e) {
            System.out.println("❌ Entrada inválida. Intente nuevamente.");
            scanner.nextLine();
        }
    }

    @Override
    public void listar() {
        if (lista.isEmpty()) {
            System.out.println("No hay artículos registrados.");
            return;
        }
        System.out.println("=== LISTA DE ARTÍCULOS ===");
        for (Producto p : lista) {
            p.mostrarDetalle();
        }
    }

    @Override
    public void modificar() {
        System.out.print("Ingrese el ID del artículo a modificar: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        for (Producto p : lista) {
            if (p.getId() == id) {
                System.out.print("Nueva descripción: ");
                String nuevaDesc = scanner.nextLine();
                System.out.print("Nuevo precio: ");
                double nuevoPrecio = scanner.nextDouble();

                p.setDescripcion(nuevaDesc);
                p.setPrecio(nuevoPrecio);
                System.out.println("✅ Artículo modificado correctamente.");
                return;
            }
        }
        System.out.println("❌ No se encontró el artículo con ID: " + id);
    }

    @Override
    public void eliminar() {
        System.out.print("Ingrese el ID del artículo a eliminar: ");
        int id = scanner.nextInt();

        for (Producto p : lista) {
            if (p.getId() == id) {
                lista.remove(p);
                System.out.println("✅ Artículo eliminado.");
                return;
            }
        }
        System.out.println("❌ No se encontró el artículo con ID: " + id);
    }
}