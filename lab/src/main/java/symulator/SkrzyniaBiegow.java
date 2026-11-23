package symulator;

public class SkrzyniaBiegow extends Komponent {
    private static final double PRZELOZENIE_WSTECZNE = 3.2;

    private int aktualnyBieg;        // -1 = wsteczny, 0 = luz, 1..iloscBiegow = biegi do przodu
    private int iloscBiegow;
    private double[] przelozenia;    // indeks = numer biegu, [0] = luz
    private Sprzeglo sprzeglo;

    public SkrzyniaBiegow() {
        this("Skrzynia 5-biegowa", 50.0, 4000.0, new Sprzeglo());
    }

    public SkrzyniaBiegow(String nazwa, double waga, double cena, Sprzeglo sprzeglo) {
        super(nazwa, waga, cena);
        this.sprzeglo = sprzeglo;
        this.iloscBiegow = 5;
        this.przelozenia = new double[]{0.0, 3.6, 2.1, 1.4, 1.0, 0.8};
        this.aktualnyBieg = 0;
    }


    public boolean zwiekszBieg() {
        if (!sprzeglo.isWcisniete()) {
            System.out.println("  [!] Nie można zmienić biegu - sprzęgło nie jest wciśnięte.");
            return false;
        }
        if (aktualnyBieg >= iloscBiegow) {
            System.out.println("  [!] Już jest najwyższy bieg.");
            return false;
        }
        aktualnyBieg++;
        return true;
    }


    public boolean zmniejszBieg() {
        if (!sprzeglo.isWcisniete()) {
            System.out.println("  [!] Nie można zmienić biegu - sprzęgło nie jest wciśnięte.");
            return false;
        }
        if (aktualnyBieg <= -1) {
            System.out.println("  [!] Już jest bieg wsteczny.");
            return false;
        }
        aktualnyBieg--;
        return true;
    }

    public void zerujBieg() {
        aktualnyBieg = 0;
    }

    public int getAktBieg() {
        return aktualnyBieg;
    }


    public double getAktPrzelozenie() {
        if (aktualnyBieg < 0) {
            return PRZELOZENIE_WSTECZNE;
        }
        return przelozenia[aktualnyBieg];
    }

    public boolean isWsteczny() {
        return aktualnyBieg < 0;
    }

    public String getNazwaBiegu() {
        if (aktualnyBieg < 0) {
            return "R";
        }
        if (aktualnyBieg == 0) {
            return "N";
        }
        return String.valueOf(aktualnyBieg);
    }

    public int getIloscBiegow() {
        return iloscBiegow;
    }

    public Sprzeglo getSprzeglo() {
        return sprzeglo;
    }

    @Override
    public String toString() {
        return super.toString() + ", bieg: " + getNazwaBiegu() + "/" + iloscBiegow
                + ", przełożenie: " + getAktPrzelozenie();
    }
}