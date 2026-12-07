package agh.po.symulator;

public class Komponent {
    private String nazwa;
    private double waga;   //  kg
    private double cena;   //  zł

    public Komponent() {
        this("nieznany komponent", 0.0, 0.0);
    }

    public Komponent(String nazwa, double waga, double cena) {
        this.nazwa = nazwa;
        this.waga = waga;
        this.cena = cena;
    }

    public String getNazwa() {
        return nazwa;
    }

    public double getWaga() {
        return waga;
    }

    public double getCena() {
        return cena;
    }

    @Override
    public String toString() {
        return nazwa + " (waga: " + waga + " kg, cena: " + cena + " zł)";
    }
}
