package controller;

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
