package agh.po.symulator;

public class Silnik extends Komponent {
    private static final int OBROTY_BIEGU_JALOWEGO = 800;

    private int maxObroty;
    private int obroty;

    public Silnik() {
        this("Silnik 1.6", 120.0, 8000.0, 6500);
    }

    public Silnik(String nazwa, double waga, double cena, int maxObroty) {
        super(nazwa, waga, cena);
        this.maxObroty = maxObroty;
        this.obroty = 0;
    }

    public void uruchom() {
        obroty = OBROTY_BIEGU_JALOWEGO;
    }

    public void zatrzymaj() {
        obroty = 0;
    }

    public void zwiekszObroty(int o) {
        if (!isUruchomiony()) {
            return;
        }
        obroty = Math.min(obroty + o, maxObroty);
    }

    public void zmniejszObroty(int o) {
        if (!isUruchomiony()) {
            return;
        }
        obroty = Math.max(obroty - o, OBROTY_BIEGU_JALOWEGO);
    }

    public boolean isUruchomiony() {
        return obroty > 0;
    }

    public int getObroty() {
        return obroty;
    }

    public int getMaxObroty() {
        return maxObroty;
    }

    @Override
    public String toString() {
        return super.toString() + ", obroty: " + obroty + "/" + maxObroty;
    }
}
