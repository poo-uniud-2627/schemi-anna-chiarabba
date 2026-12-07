// Ultimate Tris — Programmazione Orientata agli Oggetti e Laboratori, Udine, a.a. 2026-27
package tris;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/** Il computer che gioca a caso, fra le mosse valide. */
public class ACaso implements Giocatore {
    private final Random caso;

    /** Con lo stesso seme, le stesse scelte (serve a ripetere una partita). */
    public ACaso(long seme) {
        caso = new Random(seme);
    }

    @Override
    public Mossa scegli(UltimateTris partita) {
        List<Mossa> valide = new ArrayList<>();
        for (int rg = 0; rg < 3; rg++) {
            for (int cg = 0; cg < 3; cg++) {
                for (int r = 0; r < 3; r++) {
                    for (int c = 0; c < 3; c++) {
                        if (partita.isValida(rg, cg, r, c)) valide.add(new Mossa(rg, cg, r, c));
                    }
                }
            }
        }
        return valide.get(caso.nextInt(valide.size()));
    }
}
