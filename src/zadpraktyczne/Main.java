package zadpraktyczne;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {


        List<Integer> liczby = new ArrayList<>();
        liczby.add(10);
        liczby.add(3);
        liczby.add(25);
        liczby.add(7);

        List<String> napisy = new ArrayList<>();
        napisy.add("Java");
        napisy.add("Python");
        napisy.add("C++");
        napisy.add("Rust");


        Integer maxLiczba = Wyszukiwacz.znajdzMaksymalny(liczby);
        String maxNapis = Wyszukiwacz.znajdzMaksymalny(napisy);

        System.out.println("Największa liczba: " + maxLiczba);
        System.out.println("Największy napis: " + maxNapis);


        System.out.println("Posortowane liczby: " + Wyszukiwacz.sortuj(liczby));
        System.out.println("Posortowane napisy: " + Wyszukiwacz.sortuj(napisy));
    }
}
