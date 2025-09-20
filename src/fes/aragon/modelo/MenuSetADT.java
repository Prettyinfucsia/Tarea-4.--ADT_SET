package fes.aragon.modelo;

import java.util.Scanner;

public class MenuSetADT {
    private Scanner sc = new Scanner(System.in);
    private SetADT<String> set = new SetADT<>();

    public void iniciar() {
        int opcion;
        do {
            System.out.println("\n===== MENÚ SETADT =====");
            System.out.println("1. Agregar elemento");
            System.out.println("2. Eliminar elemento");
            System.out.println("3. Verificar si contiene un elemento");
            System.out.println("4. Mostrar set");
            System.out.println("5. Tamaño del set");
            System.out.println("6. Limpiar set");
            System.out.println("7. Salir");
            System.out.print("Elige opción: ");
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1:
                    System.out.print("Elemento a agregar: ");
                    String agregar = sc.nextLine();
                    set.add(agregar);
                    break;
                case 2:
                    System.out.print("Elemento a eliminar: ");
                    String eliminar = sc.nextLine();
                    set.remove(eliminar);
                    break;
                case 3:
                    System.out.print("Elemento a verificar: ");
                    String verificar = sc.nextLine();
                    System.out.println("¿Está en el set? " + set.contains(verificar));
                    break;
                case 4:
                    set.imprimir();
                    break;
                case 5:
                    System.out.println("Tamaño: " + set.size());
                    break;
                case 6:
                    set.clear();
                    System.out.println("Set limpiado.");
                    break;
                case 7:
                    System.out.println("Saliendo...");
                    break;
                default:
                    System.out.println("Opción inválida.");
            }
        } while (opcion != 7);
    }
}
