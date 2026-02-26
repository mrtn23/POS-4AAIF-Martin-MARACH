package at.spengergasse;

import java.util.ArrayList;

public class Personalbuero {

    private ArrayList<Mitarbeiter> mitarbeiter;

    public Personalbuero() {
        mitarbeiter = new ArrayList<>();
    }

    //Berechnungsmethoden-----------------------------------------------------------------------------

    public boolean aufnehmen(Mitarbeiter ma) {
        if(ma == null || ma.berechneAlter() < 15) {
            return false;
        }
        mitarbeiter.add(ma);
        return true;
    }

    public double berechneGehaltsumme() {
        double gSumme = 0.0;
        for(Mitarbeiter ma : mitarbeiter) gSumme += ma.berechneGehalt();
        return gSumme;
    }

    public double berechneDurchschnittssalter(){
        if(mitarbeiter.isEmpty()) return -99.0;
        double gesamtAlter = 0.0;
        for(Mitarbeiter ma : mitarbeiter){
            gesamtAlter += ma.berechneAlter();
        }
        return gesamtAlter / mitarbeiter.size();
    }

    public int zaehleMitarbeiter(){
        return mitarbeiter.size();
    }

    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder("Personalbuero: \n");
        if(mitarbeiter.isEmpty()) {
            sb.append("Keine Mitarbeiter vorhanden");
        } else {
            for(Mitarbeiter ma : mitarbeiter) {
                sb.append(ma.toString()).append("\n");
            }
        }
        return sb.toString();
    }

}
