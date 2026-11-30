//package symulator;
//
//public class Main {
//    public static void main(String[] args) {
//        // 1. Tworzymy samochód z komponentów
//        Sprzeglo sprzeglo = new Sprzeglo("Sprzęgło Sachs", 8.5, 1200);
//        SkrzyniaBiegow skrzynia = new SkrzyniaBiegow("Skrzynia 5-biegowa", 52, 4500, sprzeglo);
//        Silnik silnik = new Silnik("Silnik 1.8 TSI", 130, 9500, 6500);
//        Samochod auto = new Samochod("KR 12345", "Skoda Octavia", 200, silnik, skrzynia, new Pozycja(0, 0));
//
//        System.out.println("--- Stan początkowy ---");
//        System.out.println(auto.stan());
//
//        // 2. Włączenie silnika
//        auto.wlacz();
//        System.out.println("\n--- Po włączeniu ---");
//        System.out.println(auto.stan());
//
//        // 3. Zmiana biegów (najpierw próba bez sprzęgła)
//        System.out.println("\n--- Zmiana biegu bez sprzęgła ---");
//        skrzynia.zwiekszBieg();
//
//        System.out.println("\n--- Jazda ---");
//        sprzeglo.wcisnij();
//        skrzynia.zwiekszBieg();   // 1
//        sprzeglo.zwolnij();
//        silnik.zwiekszObroty(2500);
//        System.out.println(auto.stan());
//
//        sprzeglo.wcisnij();
//        skrzynia.zwiekszBieg();   // 2
//        sprzeglo.zwolnij();
//        silnik.zwiekszObroty(1500);
//        System.out.println("\n" + auto.stan());
//
//        // 4. Jazda do celu
//        double czas = auto.jedzDo(new Pozycja(30, 40));
//        System.out.println("\nPrzejechano 50 km w " + String.format("%.1f", czas * 60) + " min");
//        System.out.println("Nowa pozycja: " + auto.getAktPozycja());
//
//        sprzeglo.wcisnij();
//        skrzynia.zmniejszBieg();   // 1
//        skrzynia.zmniejszBieg();   // luz
//        sprzeglo.zwolnij();
//
//        auto.wylacz();
//        System.out.println("\n--- Po wyłączeniu ---");
//        System.out.println(auto.stan());
//
//        // 5. Kontrola prędkości: przyspiesz() i zwolnij()
//        System.out.println("\n=== Kontrola prędkości ===");
//        Sprzeglo sprzeglo2 = new Sprzeglo();
//        SkrzyniaBiegow skrzynia2 = new SkrzyniaBiegow("Skrzynia 5-biegowa", 50, 4000, sprzeglo2);
//        Samochod auto2 = new Samochod("KR 54321", "Fiat Panda", 160, new Silnik(), skrzynia2, new Pozycja());
//
//        // próba włączenia na biegu bez sprzęgła
//        sprzeglo2.wcisnij();
//        skrzynia2.zwiekszBieg();   // wrzucamy 1 przy wyłączonym silniku
//        sprzeglo2.zwolnij();
//        System.out.println("Próba włączenia na biegu:");
//        auto2.wlacz();             // zablokowane
//        sprzeglo2.wcisnij();
//        skrzynia2.zmniejszBieg();  // wracamy na luz
//        sprzeglo2.zwolnij();
//        auto2.wlacz();             // teraz działa
//
//        // ruszanie
//        sprzeglo2.wcisnij();
//        skrzynia2.zwiekszBieg();   // 1
//        sprzeglo2.zwolnij();
//
//        System.out.println("\nPrzyspieszanie:");
//        for (int i = 0; i < 10; i++) {
//            auto2.przyspiesz(1500);
//            System.out.println("  bieg " + skrzynia2.getAktBieg()
//                    + ", obroty " + auto2.getSilnik().getObroty()
//                    + ", prędkość " + String.format("%.1f", auto2.getAktPredkosc()) + " km/h");
//        }
//
//        System.out.println("\nZwalnianie:");
//        for (int i = 0; i < 10; i++) {
//            auto2.zwolnij(1500);
//            System.out.println("  bieg " + skrzynia2.getAktBieg()
//                    + ", obroty " + auto2.getSilnik().getObroty()
//                    + ", prędkość " + String.format("%.1f", auto2.getAktPredkosc()) + " km/h");
//        }
//
//        // 5b. Bieg wsteczny
//        System.out.println("\n=== Bieg wsteczny ===");
//        Sprzeglo sprzeglo3 = new Sprzeglo();
//        SkrzyniaBiegow skrzynia3 = new SkrzyniaBiegow("Skrzynia 5-biegowa", 50, 4000, sprzeglo3);
//        Samochod auto3 = new Samochod("KR 99999", "Opel Corsa", 170, new Silnik(), skrzynia3, new Pozycja(10, 0));
//        auto3.wlacz();
//
//        sprzeglo3.wcisnij();
//        skrzynia3.zmniejszBieg();   // luz -> wsteczny
//        sprzeglo3.zwolnij();
//        auto3.przyspiesz(1500);
//        System.out.println(auto3.stan());
//
//        double czasWstecz = auto3.jedzDo(new Pozycja(7, 0));
//        System.out.println("Cofnięto 3 km w " + String.format("%.1f", czasWstecz * 60) + " min");
//        System.out.println("Nowa pozycja: " + auto3.getAktPozycja());
//
//        sprzeglo3.wcisnij();
//        skrzynia3.zmniejszBieg();   // próba zejścia poniżej wstecznego
//        skrzynia3.zwiekszBieg();    // luz
//        skrzynia3.zwiekszBieg();    // 1
//        sprzeglo3.zwolnij();
//        System.out.println("Po zmianie na 1. bieg prędkość: "
//                + String.format("%.1f", auto3.getAktPredkosc()) + " km/h");
//
//
//    }
//}