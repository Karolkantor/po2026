package agh.po.symulator;

public class Sprzeglo extends Komponent {
    private boolean stanSprzegla;

    public Sprzeglo() {
        this("Sprzęgło standardowe", 8.0, 900.0);
    }

    public Sprzeglo(String nazwa, double waga, double cena) {
        super(nazwa, waga, cena);
        this.stanSprzegla = false;
    }

    public void wcisnij() {
        stanSprzegla = true;
    }

    public void zwolnij() {
        stanSprzegla = false;
    }

    public boolean isWcisniete() {
        return stanSprzegla;
    }

    @Override
    public String toString() {
        return super.toString() + ", stan: " + (stanSprzegla ? "wciśnięte" : "zwolnione");
    }
}
