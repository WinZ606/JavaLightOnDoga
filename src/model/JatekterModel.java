package model;

import java.util.ArrayList;
import java.util.List;

public class JatekterModel {
    
    private static final int PALYA_MERET = 3;
    private List<Boolean> lampakAllapota;
    private int kattintasSzamlalo;
    
    public JatekterModel() {
        kattintasSzamlalo = 0;
        feltoltLampak(false);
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
    
    
    public boolean isLampaVilagit(int sorIndex, int oszlopIndex) {
        ellenorizKoordinatat(sorIndex, oszlopIndex);
        int index = pozicioIndexe(sorIndex, oszlopIndex);
        return lampakAllapota.get(index);
    }

    public void setLampaAllapot(int sorIndex, int oszlopIndex, boolean vilagit) {
        ellenorizKoordinatat(sorIndex, oszlopIndex);
        int index = pozicioIndexe(sorIndex, oszlopIndex);
        lampakAllapota.set(index, vilagit);
    }

    public void valtLampaAllapotot(int sorIndex, int oszlopIndex) {
        boolean jelenlegi = isLampaVilagit(sorIndex, oszlopIndex);
        setLampaAllapot(sorIndex, oszlopIndex, !jelenlegi);
    }

    public void novelKattintasSzamlalo() {
        kattintasSzamlalo++;
    }

    public void mindentLeolt() {
        feltoltLampak(false);
    }

    public void mindentFelkapcsol() {
        feltoltLampak(true);
    }

    public boolean mindenLampaFelkapcsolva() {
        for (Boolean vilagit : lampakAllapota) {
            if (!Boolean.TRUE.equals(vilagit)) {
                return false;
            }
        }
        return true;
    }
    
    private void feltoltLampak(boolean alapAllapot) {
        lampakAllapota = new ArrayList<>();
        int lampakSzama = PALYA_MERET * PALYA_MERET;
        for (int index = 0; index < lampakSzama; index++) {
            lampakAllapota.add(alapAllapot);
        }
    }

    private void ellenorizKoordinatat(int sorIndex, int oszlopIndex) {
        if (sorIndex < 0 || sorIndex >= PALYA_MERET || oszlopIndex < 0 || oszlopIndex >= PALYA_MERET) {
            throw new IllegalArgumentException("Érvénytelen koordináta.");
        }
    }

    private int pozicioIndexe(int sorIndex, int oszlopIndex) {
        return sorIndex * PALYA_MERET + oszlopIndex;
    }
    
}
