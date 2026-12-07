package agh.po.symulator;


public class Pozycja {
    private double x;
    private double y;

    public Pozycja() {
        this(0, 0);
    }

    public Pozycja(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }

    public void aktualizujPozycje(double deltaX, double deltaY) {
        this.x += deltaX;
        this.y += deltaY;
    }

    public String getPozycja() {
        return "(" + x + ", " + y + ")";
    }

    public void przemiesc(double dt, double V, Pozycja cel) {
        if (dt <= 0 || V <= 0) {
            return;
        }
        double dystans = odleglosc(cel);
        double krok = V * dt / 3600.0;
        if (krok >= dystans) {
            this.x = cel.x;
            this.y = cel.y;
            return;
        }

        this.x += (cel.x - this.x) / dystans * krok;
        this.y += (cel.y - this.y) / dystans * krok;
    }

    public double odleglosc(Pozycja inna) {
        double dx = inna.x - this.x;
        double dy = inna.y - this.y;
        return Math.sqrt(dx * dx + dy * dy);
    }

    @Override
    public String toString() {
        return getPozycja();
    }
}
