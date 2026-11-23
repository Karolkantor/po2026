package symulator;

public class Samochod {
    private static final double WAGA_NADWOZIA = 800.0; // kg
    private static final double WSPOLCZYNNIK_PREDKOSCI = 30.0;
    private static final double PREDKOSC_MAX_WSTECZ = 30.0; // km/h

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
        if (stanWlaczenia) {
            return;
        }
        if (skrzynia.getAktBieg() != 0 && !skrzynia.getSprzeglo().isWcisniete()) {
            System.out.println("  [!] Nie można włączyć silnika na biegu bez wciśniętego sprzęgła.");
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


    public void przyspiesz(int obroty) {
        if (!stanWlaczenia) {
            System.out.println("  [!] Silnik jest wyłączony.");
            return;
        }
        silnik.zwiekszObroty(obroty);

        boolean maxObroty = silnik.getObroty() >= silnik.getMaxObroty();
        boolean mogeWyzej = skrzynia.getAktBieg() > 0
                && skrzynia.getAktBieg() < skrzynia.getIloscBiegow();
        if (maxObroty && mogeWyzej) {
            Sprzeglo sprzeglo = skrzynia.getSprzeglo();
            sprzeglo.wcisnij();
            skrzynia.zwiekszBieg();
            sprzeglo.zwolnij();
            silnik.zmniejszObroty((int) (silnik.getObroty() * 0.4));
        }
    }


    public void zwolnij(int obroty) {
        if (!stanWlaczenia) {
            System.out.println("  [!] Silnik jest wyłączony.");
            return;
        }
        silnik.zmniejszObroty(obroty);

        boolean niskieObroty = silnik.getObroty() <= 1200;
        if (niskieObroty && skrzynia.getAktBieg() > 1) {
            Sprzeglo sprzeglo = skrzynia.getSprzeglo();
            sprzeglo.wcisnij();
            skrzynia.zmniejszBieg();
            sprzeglo.zwolnij();
            silnik.zwiekszObroty(1500);
        }
    }


    public double jedzDo(Pozycja cel) {
        double predkosc = getAktPredkosc();
        if (predkosc == 0) {
            System.out.println("  [!] " + model + " nie może jechać (włączony? bieg? sprzęgło?).");
            return -1;
        }
        if (predkosc < 0) {
            System.out.println("  (" + model + " jedzie tyłem)");
        }
        double dystans = aktualnaPozycja.odleglosc(cel);
        aktualnaPozycja.aktualizujPozycje(cel.getX() - aktualnaPozycja.getX(),
                cel.getY() - aktualnaPozycja.getY());
        return dystans / Math.abs(predkosc);
    }

    public double getWaga() {
        return WAGA_NADWOZIA + silnik.getWaga() + skrzynia.getWaga()
                + skrzynia.getSprzeglo().getWaga();
    }

    public double getAktPredkosc() {
        if (!stanWlaczenia || skrzynia.getAktBieg() == 0 || skrzynia.getSprzeglo().isWcisniete()) {
            return 0;
        }
        double v = silnik.getObroty() / (skrzynia.getAktPrzelozenie() * WSPOLCZYNNIK_PREDKOSCI);
        if (skrzynia.isWsteczny()) {
            return -Math.min(v, PREDKOSC_MAX_WSTECZ);
        }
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