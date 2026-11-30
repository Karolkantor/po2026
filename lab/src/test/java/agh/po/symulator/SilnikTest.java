package agh.po.symulator;

import org.junit.Test;
import static org.junit.Assert.*;
import symulator.Silnik;

public class SilnikTest {

    @Test
    public void poUruchomieniuSaObrotyBieguJalowego() {
        Silnik s = new Silnik("Test", 100, 1000, 6000);
        assertFalse(s.isUruchomiony());
        s.uruchom();
        assertTrue(s.isUruchomiony());
        assertEquals(800, s.getObroty());
    }

    @Test
    public void zwiekszObrotyNiePrzekraczaMaksimum() {
        Silnik s = new Silnik("Test", 100, 1000, 6000);
        s.uruchom();
        s.zwiekszObroty(10_000);
        assertEquals(6000, s.getObroty());
    }

    @Test
    public void zmniejszObrotyNieSpadaPonizejBieguJalowego() {
        Silnik s = new Silnik("Test", 100, 1000, 6000);
        s.uruchom();
        s.zwiekszObroty(2000);        // 2800
        s.zmniejszObroty(10_000);
        assertEquals(800, s.getObroty());
    }

    @Test
    public void wylaczonySilnikIgnorujeZmianeObrotow() {
        Silnik s = new Silnik("Test", 100, 1000, 6000);
        s.zwiekszObroty(1000);
        assertEquals(0, s.getObroty());
    }

    @Test
    public void zatrzymajZerujeObroty() {
        Silnik s = new Silnik("Test", 100, 1000, 6000);
        s.uruchom();
        s.zatrzymaj();
        assertEquals(0, s.getObroty());
        assertFalse(s.isUruchomiony());
    }
}
