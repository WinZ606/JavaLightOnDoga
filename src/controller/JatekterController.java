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
    
}
