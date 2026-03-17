package exercise1;

import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Inserisci il numero di elementi da inserire (N): ");
        int n = Integer.parseInt(scanner.nextLine());

        Set<String> paroleDistinte = new HashSet<>();
        Set<String> paroleDuplicate = new HashSet<>();

        for (int i = 0; i < n; i++) {
            System.out.print("Inserisci la parola " + (i + 1) + ": ");
            String parola = scanner.nextLine();

            if (!paroleDistinte.add(parola)) {
                paroleDuplicate.add(parola);
            }
        }

        System.out.println("----------------- RISULTATI -----------------");

        System.out.println("Parole duplicate: " + paroleDuplicate);

        System.out.println("Numero di parole distinte: " + paroleDistinte.size());
        
        System.out.println("Elenco parole distinte: " + paroleDistinte);

        scanner.close();
    }
}