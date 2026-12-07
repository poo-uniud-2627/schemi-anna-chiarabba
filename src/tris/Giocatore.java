// Ultimate Tris — Programmazione Orientata agli Oggetti e Laboratori, Udine, a.a. 2026-27
package tris;

/** Chi sceglie la mossa: una persona, o il computer con una sua regola (lo schema strategia). */
public interface Giocatore {

    /**
     * La mossa di chi ha il turno.
     * Pretende: la partita non è finita.
     * Promette: una mossa valida (isValida è vero); la partita non cambia (scegli non chiama gioca).
     */
    Mossa scegli(UltimateTris partita);
}
