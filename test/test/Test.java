package test;

import controller.JatekterController;
import java.util.List;



public class Test {
    
    public static void main(String[] args) {
        futtatTeszteket();
        tesztAlapAllapotBeallitas();
    }

    private static void futtatTeszteket() {
        
    }

    private static void tesztAlapAllapotBeallitas() {
        JatekterController vezerlo = new JatekterController();
        vezerlo.alapAllapotBeallitasa();
        List<Boolean> allapot = vezerlo.getAktualisAllapot();
        ellenoriz("Az alapállapotban kilenc mezőnek kell lennie.", allapot.size() == 9);
        ellenoriz("Az alapállapotban minden lámpának sötétnek kell lennie.", osszesitVilagitokSzama(allapot) == 0);
        ellenoriz("Az alapállapot beállítása után a kattintásszámlálónak nullát kell mutatnia.", vezerlo.getKattintasokSzama() == 0);
        ellenoriz("Az alapállapotnak nyertes állapotnak kell lennie.", vezerlo.nyertesAllapot());
    }

    private static int osszesitVilagitokSzama(List<Boolean> allapot) {
        int vilagitokSzama = 0;
        for (Boolean vilagit : allapot) {
            if (Boolean.TRUE.equals(vilagit)) {
                vilagitokSzama++;
            }
        }
        return vilagitokSzama;
    }
    
    private static void ellenoriz(String hibauzenet, boolean feltetel) {
        if (!feltetel) {
            throw new AssertionError(hibauzenet);
        }
    }
    
}
