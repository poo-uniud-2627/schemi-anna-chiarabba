// Ultimate Tris — Programmazione Orientata agli Oggetti e Laboratori, Udine, a.a. 2026-27
package tris;

import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import org.junit.jupiter.api.Test;

/**
 * I test ufficiali della consegna 8, parte 3: il computer che vince se può, altrimenti blocca
 * (lo schema strategia). Le posizioni sono state trovate giocando a caso; i commenti dicono cosa
 * c'è sulla griglia quando tocca al computer.
 */
class VinceOBloccaTest {

    // Tocca a X. X ha vinto i tris piccoli 0 2 e 2 2: con 1 2 1 1 vince il tris piccolo 1 2, e la partita.
    // Prima, nell'ordine delle mosse, ci sono un blocco (0 0 0 1) e un tris piccolo che non basta (1 0 0 0).
    private static final int[][] X_PUÒ_VINCERE_LA_PARTITA = {
            {1, 2, 0, 2}, {0, 2, 0, 2}, {0, 2, 1, 1}, {1, 1, 0, 2}, {0, 2, 0, 0}, {0, 0, 0, 0}, {0, 0, 1, 2},
            {1, 2, 2, 2}, {2, 2, 2, 0}, {2, 0, 2, 2}, {2, 2, 0, 0}, {0, 0, 0, 2}, {0, 2, 2, 2}, {2, 2, 2, 2},
            {2, 2, 1, 0}, {1, 0, 1, 0}, {1, 0, 0, 2}, {2, 1, 0, 1}, {0, 1, 2, 0}, {2, 0, 1, 0}, {1, 0, 0, 1},
            {0, 1, 2, 2}, {1, 2, 2, 0}, {2, 0, 0, 2}};

    // Tocca a O, nel tris piccolo 1 0: con 1 0 2 2 vince la colonna di destra; 1 0 2 0 blocca la colonna di X.
    private static final int[][] O_PUÒ_VINCERE_O_BLOCCARE = {
            {1, 0, 0, 0}, {0, 0, 1, 0}, {1, 0, 1, 0}, {1, 0, 0, 2}, {0, 2, 1, 0}, {1, 0, 1, 2}, {1, 2, 0, 0},
            {0, 0, 2, 0}, {2, 0, 1, 0}};

    // Tocca a O, nel tris piccolo 1 2: non può vincere; 1 2 1 0 blocca la riga di X.
    private static final int[][] O_PUÒ_SOLO_BLOCCARE = {{1, 2, 1, 1}, {1, 1, 1, 2}, {1, 2, 1, 2}};

    // Tocca a O, che gioca dove vuole (X ha vinto il tris piccolo al centro, dove O è mandato).
    // L'unica mossa che vince un tris piccolo è 0 1 0 0: non nel primo tris piccolo dell'ordine.
    private static final int[][] O_GIOCA_DOVE_VUOLE = {
            {1, 1, 0, 1}, {0, 1, 2, 2}, {2, 2, 0, 1}, {0, 1, 1, 1}, {1, 1, 2, 1}, {2, 1, 2, 2}, {2, 2, 2, 0},
            {2, 0, 1, 1}, {1, 1, 1, 1}};

    // Tocca a X, che ha vinto i tris piccoli al centro e in basso a destra: con 0 0 2 1 vince quello in alto a sinistra,
    // e la partita sulla diagonale. Prima, nell'ordine delle mosse, c'è un blocco.
    private static final int[][] X_VINCE_SULLA_DIAGONALE = {
            {1, 1, 0, 2}, {0, 2, 2, 0}, {2, 0, 2, 1}, {2, 1, 2, 2}, {2, 2, 0, 0}, {0, 0, 1, 0}, {1, 0, 0, 2},
            {0, 2, 0, 0}, {0, 0, 2, 2}, {2, 2, 0, 2}, {0, 2, 1, 0}, {1, 0, 1, 1}, {1, 1, 0, 1}, {0, 1, 0, 2},
            {0, 2, 0, 1}, {0, 1, 2, 2}, {2, 2, 2, 2}, {2, 2, 1, 0}, {1, 0, 0, 0}, {0, 0, 1, 1}, {1, 1, 0, 0},
            {0, 0, 0, 0}, {0, 0, 2, 0}, {2, 0, 2, 0}, {2, 0, 2, 2}, {2, 2, 2, 0}, {2, 0, 0, 2}, {0, 2, 2, 2},
            {2, 2, 1, 1}, {2, 0, 1, 1}};

    // Tocca a O, che ha vinto i tris piccoli in alto a destra e in basso a sinistra: con 1 1 0 1 vince quello al centro,
    // e la partita sull'altra diagonale. Prima, nell'ordine delle mosse, ci sono due blocchi.
    private static final int[][] O_VINCE_SULL_ALTRA_DIAGONALE = {
            {0, 0, 2, 2}, {2, 2, 0, 0}, {0, 0, 2, 0}, {2, 0, 1, 0}, {1, 0, 0, 2}, {0, 2, 0, 0}, {0, 0, 0, 1},
            {0, 1, 2, 1}, {2, 1, 0, 2}, {0, 2, 1, 1}, {1, 1, 1, 1}, {1, 1, 0, 2}, {0, 2, 1, 0}, {1, 0, 1, 0},
            {1, 0, 2, 0}, {2, 0, 2, 0}, {2, 0, 0, 2}, {0, 2, 2, 0}, {2, 0, 1, 2}, {1, 2, 1, 0}, {1, 0, 2, 1},
            {2, 1, 0, 1}, {0, 1, 0, 2}, {0, 2, 0, 2}, {1, 1, 2, 0}, {2, 0, 0, 0}, {0, 0, 1, 1}, {1, 1, 0, 0},
            {0, 0, 0, 0}};

    private static Mossa sceglie(UltimateTris p) {
        Mossa m = new VinceOBlocca().scegli(p);
        assertNotNull(m, "scegli deve restituire una mossa");
        assertTrue(p.isValida(m.rigaGrande(), m.colonnaGrande(), m.riga(), m.colonna()),
                "la mossa " + Prove.scrivi(m) + " non è valida");
        return m;
    }

    @Test
    void allInizioSceglieUnaMossaValida() {
        sceglie(new UltimateTris());
    }

    @Test
    void vinceLaPartitaQuandoPuò() {
        UltimateTris p = Prove.gioca(X_PUÒ_VINCERE_LA_PARTITA);
        assertEquals(new Mossa(1, 2, 1, 1), sceglie(p));
    }

    @Test
    void vinceLaPartitaSullaDiagonale() {
        UltimateTris p = Prove.gioca(X_VINCE_SULLA_DIAGONALE);
        assertEquals(new Mossa(0, 0, 2, 1), sceglie(p));
    }

    @Test
    void vinceLaPartitaSullAltraDiagonale() {
        UltimateTris p = Prove.gioca(O_VINCE_SULL_ALTRA_DIAGONALE);
        assertEquals(new Mossa(1, 1, 0, 1), sceglie(p));
    }

    @Test
    void vinceUnTrisPiccoloPrimaDiBloccare() {
        UltimateTris p = Prove.gioca(O_PUÒ_VINCERE_O_BLOCCARE);
        assertEquals(new Mossa(1, 0, 2, 2), sceglie(p));
    }

    @Test
    void bloccaQuandoNonPuòVincere() {
        UltimateTris p = Prove.gioca(O_PUÒ_SOLO_BLOCCARE);
        assertEquals(new Mossa(1, 2, 1, 0), sceglie(p));
    }

    @Test
    void quandoGiocaDoveVuoleCercaInTuttiITrisPiccoli() {
        UltimateTris p = Prove.gioca(O_GIOCA_DOVE_VUOLE);
        assertEquals(new Mossa(0, 1, 0, 0), sceglie(p));
    }

    @Test
    void scegliereNonCambiaLaPartita() {
        UltimateTris p = Prove.gioca(O_GIOCA_DOVE_VUOLE);
        List<String> visto = new ArrayList<>();
        p.aggiungiSpettatore((mossa, segno) -> visto.add(Prove.scrivi(mossa)));
        String prima = fotografia(p);
        Mossa m = new VinceOBlocca().scegli(p);
        assertNotNull(m, "scegli deve restituire una mossa");
        assertEquals(prima, fotografia(p), "dopo scegli la partita deve essere come prima");
        assertEquals(List.of(), visto, "scegli non deve giocare");
    }

    @Test
    void inCentoPartiteACasoSceglieSempreSecondoLeRegole() {
        VinceOBlocca computer = new VinceOBlocca();   // lo stesso oggetto per tutte le partite
        for (long seme = 0; seme < 100; seme++) {
            Random caso = new Random(seme);
            UltimateTris p = new UltimateTris();
            while (!p.isFinita()) {
                Segno io = p.getTurno();
                List<Mossa> valide = Prove.valide(p);
                String prima = fotografia(p);
                Mossa m = computer.scegli(p);
                assertNotNull(m, "scegli deve restituire una mossa");
                assertTrue(p.isValida(m.rigaGrande(), m.colonnaGrande(), m.riga(), m.colonna()),
                        "la mossa " + Prove.scrivi(m) + " non è valida (partita a caso " + seme + ")");
                assertEquals(prima, fotografia(p), "scegli ha cambiato la partita (partita a caso " + seme + ")");
                String dove = " (partita a caso " + seme + ", mossa " + Prove.scrivi(m) + ")";
                if (valide.stream().anyMatch(v -> vinceLaPartita(p, v, io))) {
                    assertTrue(vinceLaPartita(p, m, io), "poteva vincere la partita" + dove);
                } else if (valide.stream().anyMatch(v -> vinceIlPiccolo(p, v, io))) {
                    assertTrue(vinceIlPiccolo(p, m, io), "poteva vincere un tris piccolo" + dove);
                } else if (valide.stream().anyMatch(v -> vinceIlPiccolo(p, v, io.altro()))) {
                    assertTrue(vinceIlPiccolo(p, m, io.altro()), "poteva bloccare" + dove);
                }
                // metà delle mosse a caso, metà quella scelta: così si vedono più posizioni
                Prove.gioca(p, caso.nextBoolean() ? m : Prove.aCaso(p, caso));
            }
        }
    }

    /** Le tre caselle di ogni linea (riga, colonna o diagonale) che passa per (r, c). */
    private static List<int[][]> lineePer(int r, int c) {
        List<int[][]> linee = new ArrayList<>();
        linee.add(new int[][] {{r, 0}, {r, 1}, {r, 2}});
        linee.add(new int[][] {{0, c}, {1, c}, {2, c}});
        if (r == c) linee.add(new int[][] {{0, 0}, {1, 1}, {2, 2}});
        if (r + c == 2) linee.add(new int[][] {{0, 2}, {1, 1}, {2, 0}});
        return linee;
    }

    /** Vero se il segno, messo nella casella della mossa, farebbe tris in quel tris piccolo (contando a mano le linee). */
    private static boolean vinceIlPiccolo(UltimateTris p, Mossa m, Segno s) {
        for (int[][] linea : lineePer(m.riga(), m.colonna())) {
            boolean tutte = true;
            for (int[] k : linea) {
                boolean questa = k[0] == m.riga() && k[1] == m.colonna();
                if (!questa && p.get(m.rigaGrande(), m.colonnaGrande(), k[0], k[1]) != s) tutte = false;
            }
            if (tutte) return true;
        }
        return false;
    }

    /** Vero se il segno, messo nella casella della mossa, vincerebbe il tris piccolo e con quello la partita. */
    private static boolean vinceLaPartita(UltimateTris p, Mossa m, Segno s) {
        if (!vinceIlPiccolo(p, m, s)) return false;
        for (int[][] linea : lineePer(m.rigaGrande(), m.colonnaGrande())) {
            boolean tutte = true;
            for (int[] k : linea) {
                boolean questo = k[0] == m.rigaGrande() && k[1] == m.colonnaGrande();
                if (!questo && p.getVincitore(k[0], k[1]) != s) tutte = false;
            }
            if (tutte) return true;
        }
        return false;
    }

    /** Tutto quello che si vede della partita da fuori: le 81 caselle, le mosse valide, il turno. */
    private static String fotografia(UltimateTris p) {
        StringBuilder s = new StringBuilder(p.getTurno() + ";");
        for (int a = 0; a < 3; a++) for (int b = 0; b < 3; b++) for (int r = 0; r < 3; r++) for (int c = 0; c < 3; c++) {
            Segno x = p.get(a, b, r, c);
            s.append(x == null ? (p.isValida(a, b, r, c) ? "-" : ".") : x.toString());
        }
        return s.toString();
    }
}
