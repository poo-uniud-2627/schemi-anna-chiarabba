// Ultimate Tris — Programmazione Orientata agli Oggetti e Laboratori, Udine, a.a. 2026-27
package tris;

import java.util.ArrayList;
import java.util.List;

import griglia.Griglia;

/**
 * Il computer che vince se può, altrimenti blocca. Fra le mosse valide sceglie, in quest'ordine:
 * 1. una mossa che vince la partita;
 * 2. se non c'è, una mossa che vince un tris piccolo;
 * 3. se non c'è, una mossa che blocca: una casella dove l'avversario, se ci giocasse lui,
 *    vincerebbe quel tris piccolo;
 * 4. se non c'è, una mossa valida qualunque.
 * Se a un passo le mosse buone sono più di una, ne sceglie una qualunque.
 */
public class VinceOBlocca implements Giocatore {

    @Override
    public Mossa scegli(UltimateTris partita) {
        List<Mossa> valide = new ArrayList<>();
        for (int rg = 0; rg < 3; rg++)
            for (int cg = 0; cg < 3; cg++)
                for (int r = 0; r < 3; r++)
                    for (int c = 0; c < 3; c++)
                        if (partita.isValida(rg, cg, r, c))
                            valide.add(new Mossa(rg, cg, r, c));

        if (valide.isEmpty()) {
            throw new IllegalStateException("nessuna mossa valida");
        }

        Segno io = partita.getTurno();
        for (Mossa m : valide)
            if (vinceLaPartita(partita, m, io)) return m;
        for (Mossa m : valide)
            if (vinceTrisPiccolo(partita, m, io)) return m;
        for (Mossa m : valide)
            if (vinceTrisPiccolo(partita, m, io.altro())) return m;
        return valide.get(0);
    }

    private boolean vinceTrisPiccolo(UltimateTris p, Mossa m, Segno s) {
        Griglia<Segno> copia = new Griglia<>(3, 3);
        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 3; c++) {
                Segno x = p.get(m.rigaGrande(), m.colonnaGrande(), r, c);
                if (x != null) copia.metti(r, c, x);
            }
        }
        copia.metti(m.riga(), m.colonna(), s);
        return copia.tris() == s;
    }

    private boolean vinceLaPartita(UltimateTris p, Mossa m, Segno s) {
        if (!vinceTrisPiccolo(p, m, s)) return false;
        Griglia<Segno> vincitori = new Griglia<>(3, 3);
        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 3; c++) {
                Segno v = p.getVincitore(r, c);
                if (v != null) vincitori.metti(r, c, v);
            }
        }
        vincitori.metti(m.rigaGrande(), m.colonnaGrande(), s);
        return vincitori.tris() == s;
    }
}
