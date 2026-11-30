package agh.po.symulator;

import org.junit.Test;
import static org.junit.Assert.*;
import symulator.SkrzyniaBiegow;

public class SkrzyniaBiegowTest {

    @Test
    public void bezSprzeglaNieMoznaZmienicBiegu() {
        SkrzyniaBiegow sk = new SkrzyniaBiegow();
        assertFalse(sk.zwiekszBieg());
        assertEquals(0, sk.getAktBieg());
    }

    @Test
    public void zeSprzeglemMoznaZwiekszycBieg() {
        SkrzyniaBiegow sk = new SkrzyniaBiegow();
        sk.getSprzeglo().wcisnij();
        assertTrue(sk.zwiekszBieg());
        assertEquals(1, sk.getAktBieg());
    }

    @Test
    public void nieMoznaPrzekroczycNajwyzszegoBiegu() {
        SkrzyniaBiegow sk = new SkrzyniaBiegow();
        sk.getSprzeglo().wcisnij();
        for (int i = 0; i < sk.getIloscBiegow(); i++) {
            assertTrue(sk.zwiekszBieg());
        }
        assertFalse(sk.zwiekszBieg());
        assertEquals(sk.getIloscBiegow(), sk.getAktBieg());
    }

    @Test
    public void nieMoznaZejscPonizejLuzu() {
        SkrzyniaBiegow sk = new SkrzyniaBiegow();
        sk.getSprzeglo().wcisnij();
        assertFalse(sk.zmniejszBieg());
        assertEquals(0, sk.getAktBieg());
    }

    @Test
    public void przelozenieRosnieZBiegiemALuzMaZero() {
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
    public void zerujBiegUstawiaLuz() {
        SkrzyniaBiegow sk = new SkrzyniaBiegow();
        sk.getSprzeglo().wcisnij();
        sk.zwiekszBieg();
        sk.zerujBieg();
        assertEquals(0, sk.getAktBieg());
    }
}
