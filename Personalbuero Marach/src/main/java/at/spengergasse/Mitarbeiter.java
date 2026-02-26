package at.spengergasse;

import java.time.Year;

public class Mitarbeiter {

    private String name;
    private Year gebJahr;
    private Year eintrJahr;

    public Mitarbeiter(String name, Year gebJahr, Year eintrJahr) {
        setName(name);
        setGebJahr(gebJahr);
        setEintrJahr(eintrJahr);
    }

    //setter/getter------------------------------------------------------------------------------

    public void setName(String name) {
        if(name == null) {
            throw new IllegalArgumentException("Name null");
        }
        this.name = name;
    }

    public void setGebJahr(Year gebJahr) {
        if(
            gebJahr == null ||
            gebJahr.isBefore(Year.of(1900)) ||
            gebJahr.isAfter(Year.now())
        ) {
            throw new IllegalArgumentException("Jahr ungültig");
        }
        this.gebJahr = gebJahr;
    }

    public void setEintrJahr(Year eintrJahr) {
        if(eintrJahr == null  || eintrJahr.isBefore(Year.of(1915))) {
            throw new IllegalArgumentException("Jahr ungültig");
        }
        this.eintrJahr = eintrJahr;
    }

    public String getName() {
        return name;
    }

    public Year getGebJahr() {
        return gebJahr;
    }

    public Year getEintrJahr() {
        return eintrJahr;
    }

    //Berechnungsmethoden------------------------------------------------------------------------------

    public int berechneAlter() {
        return Year.now().getValue() - gebJahr.getValue();
    }

    public int berechneDienstalter() {
        return Year.now().getValue() - eintrJahr.getValue();
    }

    public double berechneGehalt() {
        double grundGehalt = 1500;
        double bonusProDienstjahr = 50;
        return grundGehalt + bonusProDienstjahr * berechneDienstalter();
    }

    public double berechnePraemie() {
        double praemie1 = (double) berechneGehalt() * 1;
        double praemie2 = (double) berechneGehalt() * 2;
        double praemie3 = (double) berechneGehalt() * 3;
        double praemie4 = (double) berechneGehalt() / 2;
        //Variablen erstellt um flexibler die Prämien ändern zu können

        /*
        int da1 = 15;
        int da2 = 20;
        int da3 = 25;
        int da4 = 50;
        Geht leider nicht, case muss eine Konstante haben.
        */

        return switch (berechneDienstalter()) {
            case 15 -> praemie1;
            case 20 -> praemie2;
            case 25 -> praemie3;
            case 50 -> praemie4;
            default -> 0;
        };
    }



    //Ausgabemethoden------------------------------------------------------------------------------

    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder("Name: ");
        sb.append(name);
        sb.append(", Geb. Jahr: ");
        sb.append(gebJahr);
        sb.append(", Eintr. Jahr: ");
        sb.append(eintrJahr);
        sb.append(", Dienstalter: ");
        sb.append(berechneDienstalter());
        sb.append(", Gehalt: ");
        sb.append(berechneGehalt());
        sb.append(", Praemie: ");
        sb.append(berechnePraemie());
        return sb.toString();
    }

    public void print(){
        System.out.println(toString());
    }
}
