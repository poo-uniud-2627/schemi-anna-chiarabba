// Ultimate Tris — Programmazione Orientata agli Oggetti e Laboratori, Udine, a.a. 2026-27
package tris;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;
import java.util.Random;
import org.junit.jupiter.api.Test;

/** I test ufficiali della consegna 8, parte 2: la Cronaca, uno spettatore che scrive. */
class CronacaTest {

    // X fa tris nella riga in alto del tris piccolo al centro; O gioca nel centro dei tris piccoli dove è mandato.
    private static final int[][] X_VINCE_IL_CENTRO = {
            {1, 1, 0, 0}, {0, 0, 1, 1}, {1, 1, 0, 1}, {0, 1, 1, 1}, {1, 1, 0, 2}};

    // Le stesse partite dei test della consegna 7: X vince con l'ultima mossa; la seconda finisce pari.
    private static final int[][] X_VINCE_LA_PARTITA = {
            {0, 1, 0, 0}, {0, 0, 1, 0}, {1, 0, 2, 2}, {2, 2, 0, 2}, {0, 2, 1, 0}, {1, 0, 2, 0}, {2, 0, 1, 0},
            {1, 0, 2, 1}, {2, 1, 0, 2}, {0, 2, 0, 2}, {0, 2, 0, 1}, {0, 1, 2, 1}, {2, 1, 1, 1}, {1, 1, 0, 2},
            {0, 2, 0, 0}, {0, 0, 1, 1}, {1, 1, 2, 1}, {2, 1, 1, 0}, {1, 0, 1, 2}, {1, 2, 1, 0}, {1, 0, 0, 2},
            {0, 2, 1, 2}, {1, 2, 0, 0}, {0, 0, 1, 2}, {1, 2, 2, 0}, {2, 0, 1, 1}, {1, 1, 2, 2}, {2, 2, 2, 0},
            {2, 0, 2, 1}, {2, 1, 1, 2}, {1, 2, 2, 2}, {2, 2, 1, 1}, {1, 1, 2, 0}, {2, 0, 0, 0}, {2, 1, 2, 2},
            {0, 1, 1, 2}, {1, 2, 0, 2}, {0, 2, 2, 2}, {1, 2, 1, 2}};

    private static final int[][] PARI = {
            {1, 0, 0, 1}, {0, 1, 1, 2}, {1, 2, 2, 0}, {2, 0, 0, 2}, {0, 2, 1, 1}, {1, 1, 1, 2}, {1, 2, 0, 1},
            {0, 1, 0, 2}, {0, 2, 2, 0}, {2, 0, 1, 1}, {1, 1, 2, 0}, {2, 0, 1, 2}, {1, 2, 1, 1}, {1, 1, 2, 2},
            {2, 2, 0, 1}, {0, 1, 1, 1}, {1, 1, 0, 1}, {0, 1, 0, 0}, {0, 0, 2, 0}, {2, 0, 1, 0}, {1, 0, 2, 2},
            {2, 2, 1, 0}, {1, 0, 1, 1}, {1, 1, 0, 0}, {0, 0, 2, 1}, {2, 1, 1, 2}, {1, 2, 0, 2}, {0, 2, 1, 2},
            {0, 0, 1, 1}, {1, 1, 1, 0}, {1, 0, 2, 1}, {2, 1, 2, 2}, {2, 2, 1, 2}, {0, 0, 0, 1}, {0, 1, 1, 0},
            {0, 1, 0, 1}, {0, 0, 2, 2}, {2, 2, 2, 1}, {2, 1, 2, 1}, {2, 1, 2, 0}, {2, 1, 1, 1}, {1, 1, 0, 2},
            {0, 2, 2, 1}, {2, 1, 0, 0}, {2, 2, 2, 0}, {0, 2, 0, 0}, {2, 1, 0, 1}, {2, 2, 0, 2}, {0, 2, 0, 2},
            {2, 2, 0, 0}, {2, 2, 1, 1}, {2, 2, 2, 2}};

    /** Una partita con la sua cronaca, aggiunta come spettatore; poi le mosse. */
    private static Cronaca cronacaDi(int[][] mosse) {
        UltimateTris p = new UltimateTris();
        Cronaca cronaca = new Cronaca(p);
        p.aggiungiSpettatore(cronaca);
        for (int[] m : mosse) p.gioca(m[0], m[1], m[2], m[3]);
        return cronaca;
    }

    @Test
    void vuotaFinchéNonSiGioca() {
        assertEquals(List.of(), cronacaDi(new int[0][]).getRighe());
    }

    @Test
    void unaRigaPerOgniMossa() {
        Cronaca c = cronacaDi(new int[][] {{1, 1, 0, 2}, {0, 2, 1, 1}});
        assertEquals(List.of("X 1 1 0 2", "O 0 2 1 1"), c.getRighe());
    }

    @Test
    void unaRigaInPiùQuandoSiVinceUnTrisPiccolo() {
        Cronaca c = cronacaDi(X_VINCE_IL_CENTRO);
        assertEquals(List.of("X 1 1 0 0", "O 0 0 1 1", "X 1 1 0 1", "O 0 1 1 1", "X 1 1 0 2",
                "X vince il tris piccolo 1 1"), c.getRighe());
    }

    @Test
    void allaFineChiVinceLaPartita() {
        List<String> righe = cronacaDi(X_VINCE_LA_PARTITA).getRighe();
        assertEquals(List.of("X 1 2 1 2", "X vince il tris piccolo 1 2", "X vince la partita"),
                righe.subList(righe.size() - 3, righe.size()));
    }

    @Test
    void allaFinePari() {
        List<String> righe = cronacaDi(PARI).getRighe();
        assertEquals(List.of("O 2 2 2 2", "Pari"), righe.subList(righe.size() - 2, righe.size()));
    }

    @Test
    void getRigheDàUnaListaNuova() {
        UltimateTris p = new UltimateTris();
        Cronaca c = new Cronaca(p);
        p.aggiungiSpettatore(c);
        p.gioca(1, 1, 0, 2);
        List<String> righe = c.getRighe();
        p.gioca(0, 2, 1, 1);
        assertEquals(List.of("X 1 1 0 2"), righe, "la lista presa prima non deve cambiare con le mosse dopo");
        try {
            righe.clear();
        } catch (UnsupportedOperationException e) {
            // anche una lista che non si può cambiare va bene
        }
        assertEquals(List.of("X 1 1 0 2", "O 0 2 1 1"), c.getRighe());
    }

    @Test
    void soloLeMosseDopoCheÈStataAggiunta() {
        UltimateTris p = new UltimateTris();
        p.gioca(1, 1, 0, 2);
        Cronaca cronaca = new Cronaca(p);
        p.aggiungiSpettatore(cronaca);
        p.gioca(0, 2, 1, 1);
        assertEquals(List.of("O 0 2 1 1"), cronaca.getRighe());
    }

    @Test
    void aggiuntaAPartitaIniziataScriveGiusto() {
        int[][] primeQuattro = java.util.Arrays.copyOf(X_VINCE_IL_CENTRO, 4);
        UltimateTris p = Prove.gioca(primeQuattro);
        Cronaca c = new Cronaca(p);
        p.aggiungiSpettatore(c);
        p.gioca(1, 1, 0, 2);   // X vince il tris piccolo al centro
        p.gioca(0, 2, 0, 0);
        assertEquals(List.of("X 1 1 0 2", "X vince il tris piccolo 1 1", "O 0 2 0 0"), c.getRighe());

        UltimateTris q = Prove.gioca(X_VINCE_IL_CENTRO);   // il tris piccolo al centro è già vinto
        Cronaca d = new Cronaca(q);
        q.aggiungiSpettatore(d);
        q.gioca(0, 2, 0, 0);
        assertEquals(List.of("O 0 2 0 0"), d.getRighe());
    }

    @Test
    void inVentiPartiteACasoLeRigheTornano() {
        for (long seme = 0; seme < 20; seme++) {
            Random caso = new Random(seme);
            UltimateTris p = new UltimateTris();
            Cronaca cronaca = new Cronaca(p);
            p.aggiungiSpettatore(cronaca);
            int mosse = 0;
            while (!p.isFinita()) {
                Prove.gioca(p, Prove.aCaso(p, caso));
                mosse++;
            }
            int trisPiccoli = 0;
            for (int a = 0; a < 3; a++) for (int b = 0; b < 3; b++) if (p.getVincitore(a, b) != null) trisPiccoli++;
            List<String> righe = cronaca.getRighe();
            String dove = "partita a caso numero " + seme;
            assertEquals(mosse + trisPiccoli + 1, righe.size(), "una riga per mossa, una per tris piccolo, una alla fine: " + dove);
            String fine = p.getVincitore() == null ? "Pari" : p.getVincitore() + " vince la partita";
            assertEquals(fine, righe.get(righe.size() - 1), dove);
        }
    }
}
