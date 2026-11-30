package agh.po.symulator;

import org.junit.Test;
import static org.junit.Assert.*;
import symulator.Pozycja;


public class PozycjaTest {
    private static final double DELTA = 1e-9;

    @Test
    public void przemiescPrzesuwaOJedenKrokWStroneCelu() {
        Pozycja p = new Pozycja(0, 0);
        // dt = 100 ms, V = 360 km/h -> krok = 360 * 0.1 / 3600 = 0.01 km
        p.przemiesc(0.1, 360, new Pozycja(30, 40));
        // kierunek (0.6; 0.8) * 0.01
        assertEquals(0.006, p.getX(), DELTA);
        assertEquals(0.008, p.getY(), DELTA);
    }

    @Test
    public void przemiescNiePrzeskakujeCelu() {
        Pozycja p = new Pozycja(0, 0);
        // krok 0.01 km > dystans 0.005 km -> ląduje dokładnie w celu
        p.przemiesc(0.1, 360, new Pozycja(0.005, 0));
        assertEquals(0.005, p.getX(), 0.0);
        assertEquals(0.0, p.getY(), 0.0);
    }

    @Test
    public void przemiescWieleKrokowDocieraDokladnieDoCelu() {
        Pozycja p = new Pozycja(0, 0);
        Pozycja cel = new Pozycja(1, 1);
        int kroki = 0;
        while (p.odleglosc(cel) > 0 && kroki < 10_000) {
            p.przemiesc(0.1, 360, cel);
            kroki++;
        }
        assertEquals(1.0, p.getX(), 0.0);
        assertEquals(1.0, p.getY(), 0.0);
        assertEquals(142, kroki);   // ceil(sqrt(2) / 0.01)
    }

    @Test
    public void przemiescDlaPredkosciZeroNieRuszaPozycji() {
        Pozycja p = new Pozycja(2, 3);
        p.przemiesc(0.1, 0, new Pozycja(10, 10));
        assertEquals(2, p.getX(), DELTA);
        assertEquals(3, p.getY(), DELTA);
    }

    @Test
    public  void przemiescDzialaTezWUjemnymKierunku() {
        Pozycja p = new Pozycja(5, 5);
        p.przemiesc(0.1, 360, new Pozycja(0, 5));
        assertEquals(4.99, p.getX(), DELTA);
        assertEquals(5.0, p.getY(), DELTA);
    }

    @Test
    public void przemiescGdyJuzWCeluZostajeWCelu() {
        Pozycja p = new Pozycja(7, 7);
        p.przemiesc(0.1, 360, new Pozycja(7, 7));
        assertEquals(7, p.getX(), 0.0);
        assertEquals(7, p.getY(), 0.0);
    }
}
