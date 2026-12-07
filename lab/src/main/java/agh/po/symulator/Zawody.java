package agh.po.symulator;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Zawody {
    private String nazwa;
    private LocalDate data;

    public Zawody(String nazwa, LocalDate data) {
        this.nazwa = nazwa;
        this.data = data;
    }
}
