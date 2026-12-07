package agh.po.symulator;

public class Samochod {
    private static final double WAGA_NADWOZIA = 800.0; // kg
    private static final double A = 0.03; //  V = A * obr * przelozenie

    private boolean stanWlaczenia;
    private String nrRejest;
    private String model;
    private double predkoscMax;      // km/h

    private Silnik silnik;
    private SkrzyniaBiegow skrzynia;
    private Pozycja aktualnaPozycja;

    public Samochod(String nrRejest, String model, double predkoscMax,
                    Silnik silnik, SkrzyniaBiegow skrzynia, Pozycja pozycjaStartowa) {
        this.nrRejest = nrRejest;
        this.model = model;
        this.predkoscMax = predkoscMax;
        this.silnik = silnik;
        this.skrzynia = skrzynia;
        this.aktualnaPozycja = pozycjaStartowa;
        this.stanWlaczenia = false;
    }
    public Samochod() {
        this("KR 00000", "Nieznany", 180.0, new Silnik(), new SkrzyniaBiegow(), new Pozycja());
    }

    public void wlacz() {
        if (skrzynia.getAktBieg() != 0) {
            System.out.println("  [!] Nie można uruchomić silnika na wrzuconym biegu.");
            return;
        }
        silnik.uruchom();
        stanWlaczenia = true;
    }

    public void wylacz() {
        silnik.zatrzymaj();
        skrzynia.zerujBieg();
        stanWlaczenia = false;
    }

    public void przyspiesz(int deltaObroty) {
        if (!stanWlaczenia) {
            System.out.println("  [!] Silnik wyłączony.");
            return;
        }
        silnik.zwiekszObroty(deltaObroty);
    }

    public void zwolnij(int deltaObroty) {
        if (!stanWlaczenia) {
            System.out.println("  [!] Silnik wyłączony.");
            return;
        }
        silnik.zmniejszObroty(deltaObroty);
    }

    public double jedzDo(Pozycja cel) {
        double predkosc = Math.abs(getAktPredkosc());   // kierunek wyznacza cel, nie znak
        if (predkosc <= 0) {
            System.out.println("  [!] " + model + " nie może jechać (włączony? bieg? sprzęgło?).");
            return -1;
        }
        double dystans = aktualnaPozycja.odleglosc(cel);
        aktualnaPozycja.aktualizujPozycje(cel.getX() - aktualnaPozycja.getX(),
                cel.getY() - aktualnaPozycja.getY());
        return dystans / predkosc;
    }

    public double getWaga() {
        return WAGA_NADWOZIA + silnik.getWaga() + skrzynia.getWaga()
                + skrzynia.getSprzeglo().getWaga();
    }

    /** Ujemna prędkość = jazda na wstecznym. */
    public double getAktPredkosc() {
        if (!stanWlaczenia || skrzynia.getAktBieg() == 0 || skrzynia.getSprzeglo().isWcisniete()) {
            return 0;
        }
        double v = A * silnik.getObroty() * skrzynia.getAktPrzelozenie();
        double ograniczona = Math.min(Math.abs(v), predkoscMax);
        return Math.signum(v) * ograniczona;
    }

    public Pozycja getAktPozycja() {
        return aktualnaPozycja;
    }

    public Silnik getSilnik() {
        return silnik;
    }

    public SkrzyniaBiegow getSkrzynia() {
        return skrzynia;
    }

    public String getModel() {
        return model;
    }

    public String getNrRejest() {
        return nrRejest;
    }

    public boolean isWlaczony() {
        return stanWlaczenia;
    }

    public String stan() {
        return model + " [" + nrRejest + "]\n"
                + "  włączony:  " + stanWlaczenia + "\n"
                + "  silnik:    " + silnik + "\n"
                + "  skrzynia:  " + skrzynia + "\n"
                + "  sprzęgło:  " + skrzynia.getSprzeglo() + "\n"
                + "  prędkość:  " + String.format("%.1f", getAktPredkosc()) + " km/h\n"
                + "  pozycja:   " + aktualnaPozycja + "\n"
                + "  waga:      " + getWaga() + " kg";
    }

    @Override
    public String toString() {
        return model + " " + nrRejest;
    }
}