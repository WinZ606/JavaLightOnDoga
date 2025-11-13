package model;

import java.util.ArrayList;
import java.util.List;

public class JatekterModel {
    
    private static final int PALYA_MERET = 3;
    private List<Boolean> lampakAllapota;
    private int kattintasSzamlalo;
    
    public JatekterModel() {
        lampakAllapota = new ArrayList<>();
        kattintasSzamlalo = 0;
    }  
    
    public int getOldalHossz() {
        return PALYA_MERET;
    }

    public int getKattintasSzamlalo() {
        return kattintasSzamlalo;
    }

    public void setKattintasSzamlalo(int kattintasSzamlalo) {
        if (kattintasSzamlalo < 0) {
            throw new IllegalArgumentException("A kattintások száma nem lehet negatív.");
        }
        this.kattintasSzamlalo = kattintasSzamlalo;
    }

    public int getLampakSzama() {
        return lampakAllapota.size();
    }

    public List<Boolean> getLampakAllapota() {
        return new ArrayList<>(lampakAllapota);
    }

    public void setLampakAllapota(List<Boolean> ujAllapot) {
        if (ujAllapot == null) {
            throw new IllegalArgumentException("Az állapotlista nem lehet null.");
        }
        int elvartMeret = PALYA_MERET * PALYA_MERET;
        if (ujAllapot.size() != elvartMeret) {
            throw new IllegalArgumentException("Az állapotlista mérete nem egyezik a játéktér méretével.");
        }
        lampakAllapota = new ArrayList<>(ujAllapot);
    }
    
}
