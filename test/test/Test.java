package test;

import controller.JatekterController;
import java.util.ArrayList;
import java.util.List;
import model.JatekterModel;



public class Test {
    
    public static void main(String[] args) {
        futtatTeszteket();
    }

    private static void futtatTeszteket() {
        tesztAlapAllapotBeallitas();
        tesztKozepsoMezoKetszeriKattintas();
        tesztSarokKattintasCsakElhetoSzomszedokatValt();
        tesztVeletlenAllapotBeallitasNullazKattintast();
        tesztNyertesAllapotFelismereseEsVisszaallitasa();
        System.out.println("Minden teszt sikeresen lefutott!");
    }

    private static void tesztAlapAllapotBeallitas() {
        JatekterController vezerlo = new JatekterController();
        vezerlo.alapAllapotBeallitasa();
        List<Boolean> allapot = vezerlo.getAktualisAllapot();
        ellenoriz("Az alapállapotban kilenc mezőnek kell lennie.", allapot.size() == 9);
        ellenoriz("Az alapállapotban minden lámpának sötétnek kell lennie.", osszesitVilagitokSzama(allapot) == 0);
        ellenoriz("Az alapállapot beállítása után a kattintásszámlálónak nullát kell mutatnia.", vezerlo.getKattintasokSzama() == 0);
        ellenoriz("Az alapállapotnak nem szabad győzelmet jeleznie.", !vezerlo.nyertesAllapot());
    }

    private static void tesztKozepsoMezoKetszeriKattintas() {
        JatekterController vezerlo = new JatekterController();
        vezerlo.alapAllapotBeallitasa();
        vezerlo.mezoreKattintas(1, 1);
        vezerlo.mezoreKattintas(1, 1);
        List<Boolean> aktualisAllapot = vezerlo.getAktualisAllapot();
        ellenoriz("Két kattintás után a kattintásszámlálónak kettőt kell mutatnia.", vezerlo.getKattintasokSzama() == 2);
        ellenoriz("Két kattintás után minden mezőnek vissza kell térnie a sötét állapotba.", osszesitVilagitokSzama(aktualisAllapot) == 0);
        ellenoriz("Két kattintás után nem szabad győzelmet jeleznie a modellnek.", !vezerlo.nyertesAllapot());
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
    
    private static void tesztVeletlenAllapotBeallitasNullazKattintast() {
        JatekterController vezerlo = new JatekterController();
        vezerlo.alapAllapotBeallitasa();
        vezerlo.mezoreKattintas(0, 1);
        ellenoriz("Egy kattintás után a kattintásszámláló nem lehet nulla.", vezerlo.getKattintasokSzama() == 1);
        vezerlo.veletlenAllapotBeallitasa();
        ellenoriz("Véletlen állapot beállítása után a kattintásszámlálónak nullára kell visszaállnia.", vezerlo.getKattintasokSzama() == 0);
        ellenoriz("Véletlen állapot beállításakor is kilenc mezőnek kell lennie.", vezerlo.getAktualisAllapot().size() == 9);
    }
    
    private static void tesztNyertesAllapotFelismereseEsVisszaallitasa() {
        JatekterController vezerlo = new JatekterController();
        JatekterModel modell = vezerlo.getModell();
        modell.setLampakAllapota(letrehozAllapot(new boolean[]{
            true, false, false,
            false, true, false,
            false, false, true
        }));
        modell.setKattintasSzamlalo(5);
        ellenoriz("Vegyes állapotban a nyertes állapotnak hamisnak kell lennie.", !vezerlo.nyertesAllapot());
        ellenoriz("Vegyes állapotban a kattintásszámláló értékét meg kell őrizni.", vezerlo.getKattintasokSzama() == 5);
        modell.setLampakAllapota(letrehozAllapot(new boolean[]{
            true, true, true,
            true, true, true,
            true, true, true
        }));
        modell.setKattintasSzamlalo(0);
        ellenoriz("Minden lámpát felkapcsolva győzelemnek kell bekövetkeznie.", vezerlo.nyertesAllapot());
        ellenoriz("Győzelemkor a kattintásszámlálót a teszt nullára állította, ezt a modellnek engednie kell.", vezerlo.getKattintasokSzama() == 0);
    }
    
    private static List<Boolean> letrehozAllapot(boolean[] allapotTomb) {
        List<Boolean> allapot = new ArrayList<>();
        for (boolean vilagit : allapotTomb) {
            allapot.add(vilagit);
        }
        return allapot;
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
