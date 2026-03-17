package exercise3.entities;

import java.util.HashMap;
import java.util.Map;

public class RubricaTelefonica {
    private Map<String, String> contatti = new HashMap<>();

    public void inserisciContatto(String nome, String telefono) {
        contatti.put(nome, telefono);
        System.out.println("Contatto aggiunto: " + nome);
    }

    public void cancellaContatto(String nome) {
        contatti.remove(nome);
        System.out.println("Contatto rimosso: " + nome);
    }

    public void cercaPersonaPerTelefono(String telefono) {
        for (String nome : contatti.keySet()) {
            if (contatti.get(nome).equals(telefono)) {
                System.out.println("Il numero " + telefono + " appartiene a: " + nome);
                return;
            }
        }
        System.out.println("Nessun contatto trovato con il numero: " + telefono);
    }

    public void cercaTelefonoPerNome(String nome) {
        String telefono = contatti.get(nome);
        if (telefono != null) {
            System.out.println("Il numero di " + nome + " è: " + telefono);
        } else {
            System.out.println("Contatto " + nome + " non trovato.");
        }
    }

    public void stampaTuttiIContatti() {
        System.out.println("--- ELENCO RUBRICA ---");
        for (String nome : contatti.keySet()) {
            System.out.println("Nome: " + nome + " - Telefono: " + contatti.get(nome));
        }
    }
}