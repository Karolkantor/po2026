package symulator;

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
        silnik.uruchom();
        stanWlaczenia = true;
    }

    public void wylacz() {
        silnik.zatrzymaj();
        skrzynia.zerujBieg();
        stanWlaczenia = false;
    }

    public double jedzDo(Pozycja cel) {
        double predkosc = getAktPredkosc();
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

    public double getAktPredkosc() {
        if (!stanWlaczenia || skrzynia.getAktBieg() == 0 || skrzynia.getSprzeglo().isWcisniete()) {
            return 0;
        }
        double v = A * silnik.getObroty() * skrzynia.getAktPrzelozenie();
        return Math.min(v, predkoscMax);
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
