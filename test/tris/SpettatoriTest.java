// Ultimate Tris — Programmazione Orientata agli Oggetti e Laboratori, Udine, a.a. 2026-27
package tris;

import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import org.junit.jupiter.api.Test;

/**
 * I test ufficiali della consegna 8, parte 1: gli spettatori dell'UltimateTris (lo schema osservatore).
 * Gli spettatori dei test sono lambda: scrivono in una lista quello che vedono.
 */
class SpettatoriTest {

    @Test
    void unoSpettatoreVedeOgniMossaConIlSegnoDiChiLHaGiocata() {
        UltimateTris p = new UltimateTris();
        List<String> visto = new ArrayList<>();
        p.aggiungiSpettatore((mossa, segno) -> visto.add(segno + " " + Prove.scrivi(mossa)));
        p.gioca(1, 1, 0, 2);
        p.gioca(0, 2, 1, 1);
        p.gioca(1, 1, 2, 0);
        assertEquals(List.of("X 1 1 0 2", "O 0 2 1 1", "X 1 1 2 0"), visto);
    }

    @Test
    void quandoÈAvvisatoLaMossaÈGiàFatta() {
        UltimateTris p = new UltimateTris();
        List<String> visto = new ArrayList<>();
        p.aggiungiSpettatore((mossa, segno) -> visto.add(
                "nella casella " + p.get(mossa.rigaGrande(), mossa.colonnaGrande(), mossa.riga(), mossa.colonna())
                + ", tocca a " + p.getTurno()
                + ", valide: " + p.isValida(0, 2, 1, 1) + " " + p.isValida(1, 1, 1, 1)));
        p.gioca(1, 1, 0, 2);   // O è mandato nel tris piccolo 0 2
        p.gioca(0, 2, 1, 1);   // X è mandato nel tris piccolo 1 1
        assertEquals(List.of("nella casella X, tocca a O, valide: true false",
                "nella casella O, tocca a X, valide: false true"), visto);
    }

    @Test
    void sonoAvvisatiNellOrdineInCuiSonoStatiAggiunti() {
        UltimateTris p = new UltimateTris();
        List<String> visto = new ArrayList<>();
        p.aggiungiSpettatore((mossa, segno) -> visto.add("A"));
        p.aggiungiSpettatore((mossa, segno) -> visto.add("B"));
        p.aggiungiSpettatore((mossa, segno) -> visto.add("C"));
        p.gioca(1, 1, 0, 2);
        p.gioca(0, 2, 1, 1);
        assertEquals(List.of("A", "B", "C", "A", "B", "C"), visto);
    }

    @Test
    void aggiuntoDueVolteÈAvvisatoDueVolte() {
        UltimateTris p = new UltimateTris();
        List<String> visto = new ArrayList<>();
        Spettatore s = (mossa, segno) -> visto.add(Prove.scrivi(mossa));
        p.aggiungiSpettatore(s);
        p.aggiungiSpettatore(s);
        p.gioca(1, 1, 0, 2);
        assertEquals(List.of("1 1 0 2", "1 1 0 2"), visto);
    }

    @Test
    void conUnaMossaNonValidaNessunoÈAvvisato() {
        UltimateTris p = new UltimateTris();
        List<String> visto = new ArrayList<>();
        p.aggiungiSpettatore((mossa, segno) -> visto.add(Prove.scrivi(mossa)));
        p.gioca(1, 1, 0, 2);
        assertThrows(IllegalArgumentException.class, () -> p.gioca(1, 1, 0, 0));   // O deve giocare nel tris piccolo 0 2
        assertThrows(IllegalArgumentException.class, () -> p.gioca(0, 2, 3, 0));   // fuori
        assertEquals(List.of("1 1 0 2"), visto);
    }

    @Test
    void aggiuntoAPartitaIniziataVedeSoloLeMosseDopo() {
        UltimateTris p = new UltimateTris();
        p.gioca(1, 1, 0, 2);
        List<String> visto = new ArrayList<>();
        p.aggiungiSpettatore((mossa, segno) -> visto.add(segno + " " + Prove.scrivi(mossa)));
        p.gioca(0, 2, 1, 1);
        assertEquals(List.of("O 0 2 1 1"), visto);
    }

    @Test
    void ogniPartitaHaISuoiSpettatori() {
        UltimateTris p = new UltimateTris();
        UltimateTris q = new UltimateTris();
        List<String> visto = new ArrayList<>();
        p.aggiungiSpettatore((mossa, segno) -> visto.add(Prove.scrivi(mossa)));
        q.gioca(1, 1, 0, 2);
        assertEquals(List.of(), visto, "lo spettatore di una partita non vede le mosse di un'altra");
        p.gioca(2, 2, 2, 2);
        assertEquals(List.of("2 2 2 2"), visto);
    }

    @Test
    void unoSpettatoreNullLanciaIllegalArgumentException() {
        UltimateTris p = new UltimateTris();
        assertThrows(IllegalArgumentException.class, () -> p.aggiungiSpettatore(null));
        p.gioca(1, 1, 0, 2);   // e la partita va avanti
        assertEquals(Segno.X, p.get(1, 1, 0, 2));
    }

    @Test
    void inVentiPartiteACasoVedeTutteLeMosseFinoAllUltima() {
        for (long seme = 0; seme < 20; seme++) {
            Random caso = new Random(seme);
            UltimateTris p = new UltimateTris();
            List<String> visto = new ArrayList<>();
            List<String> giocate = new ArrayList<>();
            p.aggiungiSpettatore((mossa, segno) -> visto.add(segno + " " + Prove.scrivi(mossa)));
            while (!p.isFinita()) {
                Mossa m = Prove.aCaso(p, caso);
                giocate.add(p.getTurno() + " " + Prove.scrivi(m));
                Prove.gioca(p, m);
            }
            assertEquals(giocate, visto, "partita a caso numero " + seme);
        }
    }
}
