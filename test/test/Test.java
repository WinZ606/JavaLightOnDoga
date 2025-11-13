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
        tesztSarokKattintasCsakElhetoSzomszedokatValt();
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
    
    private static void tesztSarokKattintasCsakElhetoSzomszedokatValt() {
        JatekterController vezerlo = new JatekterController();
        vezerlo.alapAllapotBeallitasa();
        vezerlo.mezoreKattintas(0, 0);
        List<Boolean> aktualisAllapot = vezerlo.getAktualisAllapot();
        ellenoriz("Sarokra kattintva a kattintásszámlálónak egyet kell mutatnia.", vezerlo.getKattintasokSzama() == 1);
        ellenoriz("Sarokra kattintva a sarokmezőnek világítania kell.", Boolean.TRUE.equals(aktualisAllapot.get(pozicioIndexe(0, 0))));
        ellenoriz("Sarokra kattintva az egy sorral lejjebb lévő szomszédnak világítania kell.", Boolean.TRUE.equals(aktualisAllapot.get(pozicioIndexe(1, 0))));
        ellenoriz("Sarokra kattintva a jobb oldali szomszédnak világítania kell.", Boolean.TRUE.equals(aktualisAllapot.get(pozicioIndexe(0, 1))));
        ellenoriz("Sarokra kattintva más mező nem világíthat.", vilagitCsakMegadottMezok(aktualisAllapot, new int[]{pozicioIndexe(0, 0), pozicioIndexe(1, 0), pozicioIndexe(0, 1)}));
    }
    
    private static int pozicioIndexe(int sor, int oszlop) {
        return sor * 3 + oszlop;
    }
    
    private static boolean vilagitCsakMegadottMezok(List<Boolean> allapot, int[] elvartIndexek) {
        for (int index = 0; index < allapot.size(); index++) {
            boolean vilagit = Boolean.TRUE.equals(allapot.get(index));
            boolean szerepel = tartalmaz(elvartIndexek, index);
            if (vilagit != szerepel) {
                return false;
            }
        }
        return true;
    }
    
    private static boolean tartalmaz(int[] tomb, int keresett) {
        for (int ertek : tomb) {
            if (ertek == keresett) {
                return true;
            }
        }
        return false;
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
