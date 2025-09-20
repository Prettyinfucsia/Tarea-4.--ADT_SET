package fes.aragon.modelo;

public class TestSetADT {
    public static void main(String[] args) {
        SetADT<String> set = new SetADT<>();

        System.out.println("=== PRUEBAS SetADT ===");


        System.out.println("Agregando elementos: A, B, C, D");
        set.add("A");
        set.add("B");
        set.add("C");
        set.add("D");
        set.imprimir();

        System.out.println("Eliminando 'D'");
        set.remove("D");
        set.imprimir();


        System.out.println("¿Contiene 'C'? " + set.contains("B"));
        System.out.println("¿Contiene 'D'? " + set.contains("D"));


        System.out.println("Tamaño actual del set: " + set.size());

        System.out.println("¿Está vacío? " + set.isEmpty());

        System.out.println("Limpiando set...");
        set.clear();
        set.imprimir();
        System.out.println("¿Está vacío? " + set.isEmpty());
    }
}
