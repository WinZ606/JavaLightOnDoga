package test;

import controller.JatekterController;
import java.util.List;



public class Test {
    
    public static void main(String[] args) {
        futtatTeszteket();
    }

    private static void futtatTeszteket() {
        tesztAlapAllapotBeallitas();
        tesztKozepsoMezoKetszeriKattintas();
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

    private static void tesztKozepsoMezoKetszeriKattintas() {
        JatekterController vezerlo = new JatekterController();
        vezerlo.alapAllapotBeallitasa();
        vezerlo.mezoreKattintas(1, 1);
        vezerlo.mezoreKattintas(1, 1);
        List<Boolean> aktualisAllapot = vezerlo.getAktualisAllapot();
        ellenoriz("Két kattintás után a kattintásszámlálónak kettőt kell mutatnia.", vezerlo.getKattintasokSzama() == 2);
        ellenoriz("Két kattintás után minden mezőnek vissza kell térnie a sötét állapotba.", osszesitVilagitokSzama(aktualisAllapot) == 0);
        ellenoriz("Két kattintás után ismét nyertes állapotot kell jeleznie a modellnek.", vezerlo.nyertesAllapot());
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
