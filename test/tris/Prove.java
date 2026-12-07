// Ultimate Tris — Programmazione Orientata agli Oggetti e Laboratori, Udine, a.a. 2026-27
package tris;

import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * Quello che serve ai test della consegna 8: giocare una lista di mosse, elencare le mosse valide,
 * scegliere una mossa a caso, scrivere una mossa con i suoi quattro numeri.
 * Una mossa si scrive con quattro numeri: {rigaGrande, colonnaGrande, riga, colonna}.
 */
final class Prove {
    private Prove() {
    }

    /** Gioca le mosse, una dopo l'altra (ognuna deve essere valida). */
    static UltimateTris gioca(int[][] mosse) {
        UltimateTris p = new UltimateTris();
        for (int[] m : mosse) {
            assertTrue(p.isValida(m[0], m[1], m[2], m[3]), "la mossa " + m[0] + " " + m[1] + " " + m[2] + " " + m[3] + " deve essere valida");
            p.gioca(m[0], m[1], m[2], m[3]);
        }
        return p;
    }

    /** Le mosse valide adesso. */
    static List<Mossa> valide(UltimateTris p) {
        List<Mossa> v = new ArrayList<>();
        for (int a = 0; a < 3; a++) for (int b = 0; b < 3; b++) for (int r = 0; r < 3; r++) for (int c = 0; c < 3; c++)
            if (p.isValida(a, b, r, c)) v.add(new Mossa(a, b, r, c));
        return v;
    }

    /** Una mossa valida a caso. */
    static Mossa aCaso(UltimateTris p, Random caso) {
        List<Mossa> v = valide(p);
        return v.get(caso.nextInt(v.size()));
    }

    static void gioca(UltimateTris p, Mossa m) {
        p.gioca(m.rigaGrande(), m.colonnaGrande(), m.riga(), m.colonna());
    }

    static String scrivi(Mossa m) {
        return m.rigaGrande() + " " + m.colonnaGrande() + " " + m.riga() + " " + m.colonna();
    }
}
