package at.spengergasse;

import java.time.Year;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {
        Personalbuero pb = new Personalbuero();
        Mitarbeiter Anna = new Mitarbeiter("Anna", Year.of(1998), Year.of(2026));
        Mitarbeiter Michi = new Mitarbeiter("Michi", Year.of(1998), Year.of(2026));
        Mitarbeiter Johnny = new Mitarbeiter("Johnny", Year.of(1998), Year.of(2026));
        pb.aufnehmen(Anna);
        pb.aufnehmen(Michi);
        pb.aufnehmen(Johnny);


        System.out.println(pb.toString());

    }
}
