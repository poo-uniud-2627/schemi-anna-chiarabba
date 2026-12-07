// Ultimate Tris — Programmazione Orientata agli Oggetti e Laboratori, Udine, a.a. 2026-27
package tris;

/** Il computer più semplice: la prima mossa valida, nell'ordine rigaGrande, colonnaGrande, riga, colonna. */
public class PrimaLibera implements Giocatore {

    @Override
    public Mossa scegli(UltimateTris partita) {
        for (int rg = 0; rg < 3; rg++) {
            for (int cg = 0; cg < 3; cg++) {
                for (int r = 0; r < 3; r++) {
                    for (int c = 0; c < 3; c++) {
                        if (partita.isValida(rg, cg, r, c)) return new Mossa(rg, cg, r, c);
                    }
                }
            }
        }
        throw new IllegalStateException("nessuna mossa valida: la partita è finita");
    }
}
