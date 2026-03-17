package exercise3;

import exercise3.entities.RubricaTelefonica;

public class Main {
    public static void main(String[] args) {
        RubricaTelefonica miaRubrica = new RubricaTelefonica();

        miaRubrica.inserisciContatto("Aldo", "333123456");
        miaRubrica.inserisciContatto("Giovanni", "333987654");
        miaRubrica.inserisciContatto("Giacomo", "333555444");

        miaRubrica.stampaTuttiIContatti();
        miaRubrica.cercaTelefonoPerNome("Giovanni");
        miaRubrica.cercaPersonaPerTelefono("333555444");
        miaRubrica.cancellaContatto("Aldo");
        miaRubrica.stampaTuttiIContatti();
    }
}