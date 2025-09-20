package fes.aragon.modelo;

import java.util.ArrayList;
import java.util.List;

public class SetADT<T> {
    private List<T> elementos;

    public SetADT() {
        elementos = new ArrayList<>();
    }

    public void add(T dato) {
        if (!elementos.contains(dato)) {
            elementos.add(dato);
        }
    }

    public void remove(T dato) {
        elementos.remove(dato);
    }

    public boolean contains(T dato) {
        return elementos.contains(dato);
    }

    public int size() {
        return elementos.size();
    }

    public void clear() {
        elementos.clear();
    }

    public boolean isEmpty() {
        return elementos.isEmpty();
    }

    public void imprimir() {
        if (elementos.isEmpty()) {
            System.out.println("El set está vacío.");
        } else {
            for (T dato : elementos) {
                System.out.print(dato + " ");
            }
            System.out.println();
        }
    }

    @Override
    public String toString() {
        return elementos.toString();
    }
}
