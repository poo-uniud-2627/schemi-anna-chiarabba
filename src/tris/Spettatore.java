// Ultimate Tris — Programmazione Orientata agli Oggetti e Laboratori, Udine, a.a. 2026-27
package tris;

/** Chi vuole sapere quando si gioca una mossa (lo schema osservatore). */
public interface Spettatore {

    /**
     * Chiamato dalla partita dopo ogni mossa valida: la mossa e il segno di chi l'ha giocata.
     * Quando è chiamato la mossa è già fatta: la casella ha il segno, il turno è già dell'altro.
     * Promette: non chiama gioca (uno spettatore guarda, non gioca). Il compilatore non lo controlla.
     */
    void mossaFatta(Mossa mossa, Segno segno);
}
