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
    
}
