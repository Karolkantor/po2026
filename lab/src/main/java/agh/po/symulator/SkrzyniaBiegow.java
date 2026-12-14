package agh.po.symulator;

public class SkrzyniaBiegow extends Komponent {
    private static final int WSTECZNY = -1;
    private static final double PRZELOZENIE_WSTECZNEGO = -0.3;

    private int aktualnyBieg;        // 0 = luz, -1 = wsteczny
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

    public boolean zwiekszBieg() throws SprzegloException {
        if (!sprzeglo.isWcisniete()) {
            throw new SprzegloException("Nie można zmienić biegu - sprzęgło nie jest wciśnięte.");
        }
        if (aktualnyBieg >= iloscBiegow) {
            System.out.println("  [!] Już jest najwyższy bieg.");
            return false;
        }
        aktualnyBieg++;   // ze wstecznego (-1) przechodzi na luz (0)
        return true;
    }

    public boolean zmniejszBieg() throws SprzegloException {
        if (!sprzeglo.isWcisniete()) {
            throw new SprzegloException("Nie można zmienić biegu - sprzęgło nie jest wciśnięte.");
        }
        if (aktualnyBieg == WSTECZNY) {
            System.out.println("  [!] Już jest wsteczny.");
            return false;
        }
        if (aktualnyBieg <= 0) {
            System.out.println("  [!] Już jest luz.");
            return false;
        }
        aktualnyBieg--;
        return true;
    }

    /** Wrzuca bieg wsteczny - tylko z luzu i przy wciśniętym sprzęgle. */
    public boolean wrzucWsteczny() {
        if (!sprzeglo.isWcisniete()) {
            System.out.println("  [!] Nie można zmienić biegu - sprzęgło nie jest wciśnięte.");
            return false;
        }
        if (aktualnyBieg != 0) {
            System.out.println("  [!] Wsteczny można wrzucić tylko z luzu.");
            return false;
        }
        aktualnyBieg = WSTECZNY;
        return true;
    }

    public boolean isWsteczny() {
        return aktualnyBieg == WSTECZNY;
    }

    public void zerujBieg() {
        aktualnyBieg = 0;
    }

    public int getAktBieg() {
        return aktualnyBieg;
    }

    public double getAktPrzelozenie() {
        if (aktualnyBieg == WSTECZNY) {
            return PRZELOZENIE_WSTECZNEGO;
        }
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
        String bieg = (aktualnyBieg == WSTECZNY) ? "R" : String.valueOf(aktualnyBieg);
        return super.toString() + ", bieg: " + bieg + "/" + iloscBiegow
                + ", przełożenie: " + getAktPrzelozenie();
    }
}