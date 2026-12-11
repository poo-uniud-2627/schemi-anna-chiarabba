// Ultimate Tris — Programmazione Orientata agli Oggetti e Laboratori, Udine, a.a. 2026-27
// Consegna 7: la soluzione del docente. Consegna 8: da scrivere gli spettatori (aggiungiSpettatore e l'avviso in gioca).
package tris;

import java.util.ArrayList;
import java.util.List;

import griglia.Griglia;

/**
 * Una partita di Ultimate Tris: nove tris piccoli dentro un tris grande, 3 × 3.
 * Una casella si indica con quattro numeri da 0 a 2: rigaGrande e colonnaGrande dicono il tris
 * piccolo, riga e colonna la casella dentro il tris piccolo (dall'alto e da sinistra).
 *
 * Le regole:
 * 1. Comincia X; poi si gioca a turno. Si gioca in una casella vuota.
 * 2. La casella in cui si gioca manda l'altro nel tris piccolo nella stessa posizione: chi gioca
 *    nella casella (riga, colonna) di un tris piccolo manda l'avversario nel tris piccolo
 *    (riga, colonna) del tris grande. Alla prima mossa si gioca dove si vuole.
 * 3. Un tris piccolo lo vince chi ci fa tris per primo; da quel momento lì non si gioca più.
 *    Un tris piccolo pieno senza tris non lo vince nessuno.
 * 4. Se il tris piccolo dove si è mandati è già vinto o pieno, si gioca in qualunque tris piccolo
 *    non vinto e non pieno.
 * 5. Vince la partita chi vince tre tris piccoli in fila (riga, colonna o diagonale del tris grande):
 *    lì la partita finisce, e non si gioca più.
 *    Se non resta nessuna mossa possibile e nessuno ha vinto, la partita finisce pari.
 */
public class UltimateTris {
    private final Griglia<Griglia<Segno>> grande = new Griglia<>(3, 3);
    private Segno turno = Segno.X;
    private int rigaMandato = -1;      // il tris piccolo dove si è mandati; -1: dove si vuole
    private int colonnaMandato = -1;
    private final List<Spettatore> spettatori = new ArrayList<>();

    /** Una partita nuova: tutte le caselle vuote, tocca a X, si gioca dove si vuole, nessuno spettatore. */
    public UltimateTris() {
        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 3; c++) {
                grande.metti(r, c, new Griglia<>(3, 3));
            }
        }
    }

    /**
     * Da adesso lo spettatore è avvisato dopo ogni mossa valida, dopo quelli aggiunti prima.
     * Aggiunto due volte, è avvisato due volte. Se spettatore è null lancia IllegalArgumentException.
     */
    public void aggiungiSpettatore(Spettatore spettatore) {
        if (spettatore == null) {
            throw new IllegalArgumentException("spettatore null");
        }

        spettatori.add(spettatore);
    }

    /** Chi deve giocare adesso: X o O. */
    public Segno getTurno() {
        return turno;
    }

    /** Il segno nella casella, o null se è vuota. Se uno dei numeri non è fra 0 e 2 lancia IllegalArgumentException. */
    public Segno get(int rigaGrande, int colonnaGrande, int riga, int colonna) {
        return grande.get(rigaGrande, colonnaGrande).get(riga, colonna);
    }

    /** Chi ha vinto il tris piccolo (rigaGrande, colonnaGrande), o null se non l'ha vinto nessuno. Se fuori, IllegalArgumentException. */
    public Segno getVincitore(int rigaGrande, int colonnaGrande) {
        return grande.get(rigaGrande, colonnaGrande).tris();
    }

    /** Chi ha vinto la partita, o null se non l'ha vinta nessuno (ancora, o perché è finita pari). */
    public Segno getVincitore() {
        Griglia<Segno> vincitori = new Griglia<>(3, 3);   // chi ha vinto ogni tris piccolo, ricavato adesso
        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 3; c++) {
                Segno v = getVincitore(r, c);
                if (v != null) vincitori.metti(r, c, v);
            }
        }
        return vincitori.tris();
    }

    /** Vero se la partita è finita: qualcuno l'ha vinta, o non resta nessuna mossa possibile. */
    public boolean isFinita() {
        if (getVincitore() != null) return true;
        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 3; c++) {
                if (isAperto(r, c)) return false;
            }
        }
        return true;
    }

    /**
     * Vero se chi ha il turno può giocare in quella casella, secondo le regole: i numeri fra 0 e 2,
     * la partita non finita, la casella vuota, il tris piccolo non vinto, e quello dove si è mandati
     * (o uno qualunque non vinto e non pieno, se quello dove si è mandati è vinto o pieno).
     */
    public boolean isValida(int rigaGrande, int colonnaGrande, int riga, int colonna) {
        if (!grande.isDentro(rigaGrande, colonnaGrande) || !grande.isDentro(riga, colonna)) return false;
        if (isFinita()) return false;
        if (!isAperto(rigaGrande, colonnaGrande)) return false;
        if (!grande.get(rigaGrande, colonnaGrande).isVuota(riga, colonna)) return false;
        boolean liberi = rigaMandato < 0 || !isAperto(rigaMandato, colonnaMandato);
        return liberi || (rigaGrande == rigaMandato && colonnaGrande == colonnaMandato);
    }

    /**
     * Mette il segno di chi ha il turno nella casella, e passa il turno all'altro; poi avvisa gli
     * spettatori, nell'ordine in cui sono stati aggiunti, con la mossa e il segno di chi l'ha giocata.
     * Se la mossa non è valida (isValida è falso) lancia IllegalArgumentException: la partita non cambia
     * e nessuno è avvisato.
     */
    public void gioca(int rigaGrande, int colonnaGrande, int riga, int colonna) {
        if (!isValida(rigaGrande, colonnaGrande, riga, colonna)) {
            throw new IllegalArgumentException("mossa non valida");
        }
        Segno chiGioca = turno;
        grande.get(rigaGrande, colonnaGrande).metti(riga, colonna, turno);
        rigaMandato = riga;
        colonnaMandato = colonna;
        turno = turno.altro();
        Mossa mossa = new Mossa(rigaGrande, colonnaGrande, riga, colonna);
        for (Spettatore s : new ArrayList<>(spettatori)) {
            s.mossaFatta(mossa, chiGioca);
        }
    }

    /** Vero se nel tris piccolo si può ancora giocare: non vinto e non pieno. */
    private boolean isAperto(int rigaGrande, int colonnaGrande) {
        Griglia<Segno> piccola = grande.get(rigaGrande, colonnaGrande);
        return piccola.tris() == null && !piccola.isPiena();
    }
}
