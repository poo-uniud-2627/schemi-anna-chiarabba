// Ultimate Tris — Programmazione Orientata agli Oggetti e Laboratori, Udine, a.a. 2026-27
package tris;

/**
 * Cento partite fra due computer per ogni coppia, cinquanta con X a uno e cinquanta all'altro.
 * Non sa quali computer fanno giocare: chiede la mossa a un Giocatore, qualunque sia.
 * Funziona quando la consegna 8 è scritta.
 */
public class CentoPartite {
    public static void main(String[] args) {
        confronta("VinceOBlocca", "PrimaLibera");
        confronta("VinceOBlocca", "ACaso");
        confronta("PrimaLibera", "ACaso");
    }

    private static void confronta(String nomeA, String nomeB) {
        int vintiA = 0, vintiB = 0, pari = 0;
        for (int i = 0; i < 100; i++) {
            Giocatore a = crea(nomeA, i), b = crea(nomeB, 1000 + i);
            boolean aConX = i % 2 == 0;
            Segno vincitore = gioca(aConX ? a : b, aConX ? b : a);
            if (vincitore == null) pari++;
            else if ((vincitore == Segno.X) == aConX) vintiA++;
            else vintiB++;
        }
        System.out.println(nomeA + " contro " + nomeB + ": " + vintiA + " vinte, " + vintiB + " perse, " + pari + " pari");
    }

    /** Un computer dal nome; il seme serve solo ad ACaso. */
    private static Giocatore crea(String nome, long seme) {
        if (nome.equals("VinceOBlocca")) return new VinceOBlocca();
        if (nome.equals("PrimaLibera")) return new PrimaLibera();
        return new ACaso(seme);
    }

    /** Una partita fino alla fine; chi ha vinto, o null se è pari. */
    private static Segno gioca(Giocatore perX, Giocatore perO) {
        UltimateTris partita = new UltimateTris();
        while (!partita.isFinita()) {
            Giocatore g = partita.getTurno() == Segno.X ? perX : perO;
            Mossa m = g.scegli(partita);
            partita.gioca(m.rigaGrande(), m.colonnaGrande(), m.riga(), m.colonna());
        }
        return partita.getVincitore();
    }
}
