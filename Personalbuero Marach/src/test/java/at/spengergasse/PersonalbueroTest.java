package at.spengergasse;

import org.junit.jupiter.api.Test;

import java.time.Year;

import static org.junit.jupiter.api.Assertions.*;

class PersonalbueroTest {

    @org.junit.jupiter.api.BeforeEach
    void setUp() {
    }

    @org.junit.jupiter.api.AfterEach
    void tearDown() {
    }

    @Test
    void ma_Anna_dienstalter_is_10_Praemie_is_0() {
        Mitarbeiter Anna = new Mitarbeiter("Anna", Year.of(1998), Year.of(2016));
        assertEquals(0, Anna.berechnePraemie());
    }

    @Test
    void ma_Michi_dienstalter_is_15_Praemie_is_2250_15x50plus1500_x1() {
        Mitarbeiter Michi = new Mitarbeiter("Michi", Year.of(1990), Year.of(2011));
        assertEquals(2250, Michi.berechnePraemie());
    }

    @Test
    void ma_Andi_dienstalter_is_20_Praemie_is_5000_20x50plus1500_x2() {
        Mitarbeiter Andi = new Mitarbeiter("Andi", Year.of(1990), Year.of(2006));
        assertEquals(5000, Andi.berechnePraemie());
    }

    @Test
    void ma_Klara_dienstalter_is_25_Praemie_is_8250_25x50plus1500_x3(){
        Mitarbeiter Klara = new Mitarbeiter("Klara", Year.of(1998), Year.of(2001));
        assertEquals(8250, Klara.berechnePraemie());
    }

    @Test
    void ma_Bernard_dienstalter_is_50_Praemie_is_2000_50x50plus1500_div2(){
        Mitarbeiter Bernard = new Mitarbeiter("Bernard", Year.of(1955), Year.of(1976));
        assertEquals(2000, Bernard.berechnePraemie());
    }

    @Test
    void aufnehmenReturnsTrue() {
        Personalbuero pb = new Personalbuero();
        Mitarbeiter Anna = new Mitarbeiter("Anna", Year.of(2006), Year.of(2024));
        Mitarbeiter Michi = new Mitarbeiter("Michi", Year.of(2006), Year.of(2024));
        pb.aufnehmen(Michi);
        assertTrue(pb.aufnehmen(Anna));
    }

    @Test
    void ma_berechnegehalt_4500_3xgg1500() {
        Personalbuero pb = new Personalbuero();
        Mitarbeiter Anna = new Mitarbeiter("Anna", Year.of(1998), Year.of(2026));
        Mitarbeiter Michi = new Mitarbeiter("Michi", Year.of(1998), Year.of(2026));
        Mitarbeiter Johnny = new Mitarbeiter("Johnny", Year.of(1998), Year.of(2026));
        pb.aufnehmen(Anna);
        pb.aufnehmen(Michi);
        pb.aufnehmen(Johnny);
        assertEquals(4500, pb.berechneGehaltsumme());
    }

    @Test
    void ma_berechneGehalt_4800_3xgg1500plus3x2jhrx50() {
        Personalbuero pb = new Personalbuero();
        Mitarbeiter Anna = new Mitarbeiter("Anna", Year.of(1998), Year.of(2024));
        Mitarbeiter Michi = new Mitarbeiter("Michi", Year.of(1998), Year.of(2024));
        Mitarbeiter Johnny = new Mitarbeiter("Johnny", Year.of(1998), Year.of(2024));
        pb.aufnehmen(Anna);
        pb.aufnehmen(Michi);
        pb.aufnehmen(Johnny);
        assertEquals(4800, pb.berechneGehaltsumme());
    }

    @Test
    void ma_berechneDurchschnittsalter_20_3xalter20(){
        Personalbuero pb = new Personalbuero();
        Mitarbeiter Anna = new Mitarbeiter("Anna", Year.of(2006), Year.of(2024));
        Mitarbeiter Michi = new Mitarbeiter("Michi", Year.of(2006), Year.of(2024));
        Mitarbeiter Johnny = new Mitarbeiter("Johnny", Year.of(2006), Year.of(2024));
        pb.aufnehmen(Anna);
        pb.aufnehmen(Michi);
        pb.aufnehmen(Johnny);
        assertEquals(20, pb.berechneDurchschnittssalter());
    }

    @Test
    void pb_berechneDurchschnittsalter_34_1xalter22_2xalter40(){
        Personalbuero pb = new Personalbuero();
        Mitarbeiter Anna = new Mitarbeiter("Anna", Year.of(2004), Year.of(2024));
        Mitarbeiter Michi = new Mitarbeiter("Michi", Year.of(1986), Year.of(2024));
        Mitarbeiter Johnny = new Mitarbeiter("Johnny", Year.of(1986), Year.of(2024));
        pb.aufnehmen(Anna);
        pb.aufnehmen(Michi);
        pb.aufnehmen(Johnny);
        assertEquals(34, pb.berechneDurchschnittssalter());
    }

    @Test
    void pb_berechneDurchschnittsalter_35k5_alter20_alter30_alter40_alter52(){
        Personalbuero pb = new Personalbuero();
        Mitarbeiter Anna = new Mitarbeiter("Anna", Year.of(2006), Year.of(2024));
        Mitarbeiter Michi = new Mitarbeiter("Michi", Year.of(1996), Year.of(2024));
        Mitarbeiter Johnny = new Mitarbeiter("Johnny", Year.of(1986), Year.of(2024));
        Mitarbeiter Sandra = new Mitarbeiter("Sandra", Year.of(1974), Year.of(2024));
        pb.aufnehmen(Anna);
        pb.aufnehmen(Michi);
        pb.aufnehmen(Johnny);
        pb.aufnehmen(Sandra);
        assertEquals(35.5, pb.berechneDurchschnittssalter());
    }

    @Test
    void pb_zaehleMitarbeiter_4_6(){
        Personalbuero pb = new Personalbuero();
        Mitarbeiter Anna = new Mitarbeiter("Anna", Year.of(2006), Year.of(2024));
        Mitarbeiter Michi = new Mitarbeiter("Michi", Year.of(1996), Year.of(2024));
        Mitarbeiter Johnny = new Mitarbeiter("Johnny", Year.of(1986), Year.of(2024));
        Mitarbeiter Sandra = new Mitarbeiter("Sandra", Year.of(1974), Year.of(2024));
        Mitarbeiter Gerald = new Mitarbeiter("Gerald", Year.of(1974), Year.of(2024));
        Mitarbeiter Klara = new Mitarbeiter("Klara", Year.of(1974), Year.of(2024));
        pb.aufnehmen(Anna);
        pb.aufnehmen(Michi);
        pb.aufnehmen(Johnny);
        pb.aufnehmen(Sandra);
        assertEquals(4, pb.zaehleMitarbeiter());
        pb.aufnehmen(Gerald);
        pb.aufnehmen(Klara);
        assertEquals(6, pb.zaehleMitarbeiter());
    }
}