package controller;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import model.JatekterModel;

public class JatekterController {
    
    private final JatekterModel modell;
    private Random veletlen;

    public JatekterController() {
        this(new JatekterModel());
    }

    public JatekterController(JatekterModel modell) {
        if (modell == null) {
            throw new IllegalArgumentException("A modell nem lehet null.");
        }
        this.modell = modell;
        this.veletlen = new Random();
    }

    public JatekterModel getModell() {
        return modell;
    }
    
    public void setVeletlen(Random veletlen) {
        if (veletlen == null) {
            this.veletlen = new Random();
        } else {
            this.veletlen = veletlen;
        }
    }
    
    public void mezoreKattintas(int sorIndex, int oszlopIndex) {
        modell.valtLampaAllapotot(sorIndex, oszlopIndex);
        kapcsolSzomszedokat(sorIndex, oszlopIndex);
        modell.novelKattintasSzamlalo();
    }
    
    public void alapAllapotBeallitasa() {
        modell.mindentLeolt();
        modell.setKattintasSzamlalo(0);
    }

    public void veletlenAllapotBeallitasa() {
        List<Boolean> ujAllapot = new ArrayList<>();
        int lampakSzama = modell.getLampakSzama();
        for (int index = 0; index < lampakSzama; index++) {
            ujAllapot.add(veletlen.nextBoolean());
        }
        modell.setLampakAllapota(ujAllapot);
        modell.setKattintasSzamlalo(0);
    }

    public int getKattintasokSzama() {
        return modell.getKattintasSzamlalo();
    }

    public List<Boolean> getAktualisAllapot() {
        return modell.getLampakAllapota();
    }

    public boolean nyertesAllapot() {
        return modell.mindenLampaFelkapcsolva();
    }

    public boolean isLampaVilagit(int sorIndex, int oszlopIndex) {
        return modell.isLampaVilagit(sorIndex, oszlopIndex);
    }
    
    private void kapcsolSzomszedokat(int sorIndex, int oszlopIndex) {
        int utolsoIndex = modell.getOldalHossz() - 1;
        if (sorIndex > 0) {
            modell.valtLampaAllapotot(sorIndex - 1, oszlopIndex);
        }
        if (sorIndex < utolsoIndex) {
            modell.valtLampaAllapotot(sorIndex + 1, oszlopIndex);
        }
        if (oszlopIndex > 0) {
            modell.valtLampaAllapotot(sorIndex, oszlopIndex - 1);
        }
        if (oszlopIndex < utolsoIndex) {
            modell.valtLampaAllapotot(sorIndex, oszlopIndex + 1);
        }
    }
    
}
