package zadpraktyczne;

import java.util.Collections;
import java.util.List;

public class Wyszukiwacz<T extends Comparable<T>> {

    public static <T extends Comparable<T>> T znajdzMaksymalny(List<T> lista) {
        if (lista == null || lista.isEmpty()) {
            throw new IllegalArgumentException("Lista nie może być pusta!");
        }

        T max = lista.get(0);
        for (T element : lista) {
            if (element.compareTo(max) > 0) {
                max = element;
            }
        }
        return max;
    }

    public static <T extends Comparable<T>> List<T> sortuj(List<T> lista) {
        if (lista == null) {
            throw new IllegalArgumentException("Lista nie może być null!");
        }

        Collections.sort(lista);
        return lista;
    }
}
