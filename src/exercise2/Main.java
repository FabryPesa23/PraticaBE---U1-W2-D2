package exercise2;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        int n = 10;
        System.out.println("1. Generazione lista ordinata di " + n + " elementi:");
        List<Integer> listaCasuale = generaListaOrdinata(n);
        System.out.println(listaCasuale);

        System.out.println("\n2. Lista seguita dal suo inverso:");
        List<Integer> listaSpecchiata = generaSpecchio(listaCasuale);
        System.out.println(listaSpecchiata);

        System.out.println("\n3. Stampa posizioni pari:");
        stampaPosizioni(listaSpecchiata, true);

        System.out.println("\n3. Stampa posizioni dispari:");
        stampaPosizioni(listaSpecchiata, false);
    }

    public static List<Integer> generaListaOrdinata(int n) {
        List<Integer> lista = new ArrayList<>();
        Random random = new Random();

        for (int i = 0; i < n; i++) {
            lista.add(random.nextInt(101));
        }

        Collections.sort(lista);
        return lista;
    }

    public static List<Integer> generaSpecchio(List<Integer> listaOriginale) {
        List<Integer> nuovaLista = new ArrayList<>(listaOriginale);

        List<Integer> copiaInversa = new ArrayList<>(listaOriginale);
        Collections.reverse(copiaInversa);

        nuovaLista.addAll(copiaInversa);
        return nuovaLista;
    }

    public static void stampaPosizioni(List<Integer> lista, boolean pari) {
        System.out.print("Elementi in posizioni " + (pari ? "PARI" : "DISPARI") + ": ");
        for (int i = 0; i < lista.size(); i++) {
            if (pari) {
                if (i % 2 == 0) System.out.print(lista.get(i) + " ");
            } else {
                if (i % 2 != 0) System.out.print(lista.get(i) + " ");
            }
        }
        System.out.println();
    }
}