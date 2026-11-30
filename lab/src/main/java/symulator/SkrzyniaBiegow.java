package symulator;

public class SkrzyniaBiegow extends Komponent {
    private int aktualnyBieg;        // 0 = luz
    private int iloscBiegow;
    private double[] przelozenia;
    private Sprzeglo sprzeglo;

    public SkrzyniaBiegow() {
        this("Skrzynia 5-biegowa", 50.0, 4000.0, new Sprzeglo());
    }

    public SkrzyniaBiegow(String nazwa, double waga, double cena, Sprzeglo sprzeglo) {
        super(nazwa, waga, cena);
        this.sprzeglo = sprzeglo;
        this.iloscBiegow = 5;
        this.przelozenia = new double[]{0.0, 0.3, 0.5, 0.75, 1.0, 1.25};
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
        if (aktualnyBieg <= 0) {
            System.out.println("  [!] Już jest luz.");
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
        return przelozenia[aktualnyBieg];
    }

    public int getIloscBiegow() {
        return iloscBiegow;
    }

    public Sprzeglo getSprzeglo() {
        return sprzeglo;
    }

    @Override
    public String toString() {
        return super.toString() + ", bieg: " + aktualnyBieg + "/" + iloscBiegow
                + ", przełożenie: " + getAktPrzelozenie();
    }
}