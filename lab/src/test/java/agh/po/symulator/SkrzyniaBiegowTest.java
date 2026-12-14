package agh.po.symulator;

import org.junit.Test;
import static org.junit.Assert.*;

public class SkrzyniaBiegowTest {

    @Test
    public void bezSprzeglaNieMoznaZmienicBiegu() {
        SkrzyniaBiegow sk = new SkrzyniaBiegow();
        try {
            sk.zwiekszBieg();
            fail("Oczekiwano wyjątku SprzegloException");
        } catch (SprzegloException e) {
            assertEquals(0, sk.getAktBieg());
        }
    }

    @Test
    public void zeSprzeglemMoznaZwiekszycBieg() throws SprzegloException {
        SkrzyniaBiegow sk = new SkrzyniaBiegow();
        sk.getSprzeglo().wcisnij();
        assertTrue(sk.zwiekszBieg());
        assertEquals(1, sk.getAktBieg());
    }

    @Test
    public void nieMoznaPrzekroczycNajwyzszegoBiegu() throws SprzegloException {
        SkrzyniaBiegow sk = new SkrzyniaBiegow();
        sk.getSprzeglo().wcisnij();
        for (int i = 0; i < sk.getIloscBiegow(); i++) {
            assertTrue(sk.zwiekszBieg());
        }
        assertFalse(sk.zwiekszBieg());
        assertEquals(sk.getIloscBiegow(), sk.getAktBieg());
    }

    @Test
    public void nieMoznaZejscPonizejLuzu() throws SprzegloException {
        SkrzyniaBiegow sk = new SkrzyniaBiegow();
        sk.getSprzeglo().wcisnij();
        assertFalse(sk.zmniejszBieg());
        assertEquals(0, sk.getAktBieg());
    }

    @Test
    public void przelozenieRosnieZBiegiemALuzMaZero() throws SprzegloException {
        SkrzyniaBiegow sk = new SkrzyniaBiegow();
        assertEquals(0.0, sk.getAktPrzelozenie(), 0.0);   // luz
        sk.getSprzeglo().wcisnij();
        double poprzednie = 0.0;
        for (int i = 0; i < sk.getIloscBiegow(); i++) {
            sk.zwiekszBieg();
            assertTrue(sk.getAktPrzelozenie() > poprzednie);
            poprzednie = sk.getAktPrzelozenie();
        }
    }

    @Test
    public void zerujBiegUstawiaLuz() throws SprzegloException {
        SkrzyniaBiegow sk = new SkrzyniaBiegow();
        sk.getSprzeglo().wcisnij();
        sk.zwiekszBieg();
        sk.zerujBieg();
        assertEquals(0, sk.getAktBieg());
    }
}
