package cwiczenie;

public class ParaUporzadkowana<K, V> {
    private K klucz;
    private V wartosc;

    public ParaUporzadkowana(K klucz, V wartosc) {
        this.klucz = klucz;
        this.wartosc = wartosc;
    }

    public K getKlucz() {
        return klucz;
    }

    public V getWartosc() {
        return wartosc;
    }

    public static void main(String[] args) {
        ParaUporzadkowana<String, Integer> para =
                new ParaUporzadkowana<>("wiek", 25);

        System.out.println("Klucz: " + para.getKlucz());
        System.out.println("Wartość: " + para.getWartosc());
    }
}
