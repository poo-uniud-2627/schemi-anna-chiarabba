// Ultimate Tris — Programmazione Orientata agli Oggetti e Laboratori, Udine, a.a. 2026-27
package tris;

import java.util.Scanner;

/**
 * L'Ultimate Tris contro il computer, nel terminale: voi siete X e cominciate, il computer è O.
 * Funziona quando la consegna 8 è scritta. Le caselle dove si può giocare sono segnate con un trattino.
 */
public class UltimateContro {
    public static void main(String[] args) {
        UltimateTris partita = new UltimateTris();
        Giocatore computer = new VinceOBlocca();              // per cambiare computer: questa riga
        Cronaca cronaca = new Cronaca(partita);
        partita.aggiungiSpettatore(cronaca);
        partita.aggiungiSpettatore((mossa, segno) -> {        // uno spettatore scritto con una lambda
            if (segno == Segno.O) {
                System.out.println("Il computer gioca " + mossa.rigaGrande() + " " + mossa.colonnaGrande()
                        + " " + mossa.riga() + " " + mossa.colonna());
            }
        });
        Scanner tastiera = new Scanner(System.in);
        while (!partita.isFinita()) {
            if (partita.getTurno() == Segno.X) {
                stampa(partita);
                System.out.print("Tocca a voi: tris piccolo (riga e colonna) e casella (riga e colonna), da 0 a 2: ");
                int rg = tastiera.nextInt(), cg = tastiera.nextInt(), r = tastiera.nextInt(), c = tastiera.nextInt();
                if (!partita.isValida(rg, cg, r, c)) {
                    System.out.println("Mossa non valida: di nuovo. Si può giocare solo nelle caselle con il trattino.");
                    continue;
                }
                partita.gioca(rg, cg, r, c);
            } else {
                Mossa m = computer.scegli(partita);
                partita.gioca(m.rigaGrande(), m.colonnaGrande(), m.riga(), m.colonna());
            }
        }
        stampa(partita);
        System.out.println("La cronaca:");
        for (String riga : cronaca.getRighe()) System.out.println("  " + riga);
    }

    /** Il tris grande: un punto per le caselle vuote, un trattino dove si può giocare adesso. */
    private static void stampa(UltimateTris partita) {
        System.out.println();
        for (int rg = 0; rg < 3; rg++) {
            for (int r = 0; r < 3; r++) {
                StringBuilder s = new StringBuilder();
                for (int cg = 0; cg < 3; cg++) {
                    for (int c = 0; c < 3; c++) {
                        Segno x = partita.get(rg, cg, r, c);
                        if (x != null) s.append(x);
                        else if (partita.isValida(rg, cg, r, c)) s.append('-');
                        else s.append('.');
                        s.append(' ');
                    }
                    if (cg < 2) s.append("| ");
                }
                System.out.println(s.toString().stripTrailing());
            }
            if (rg < 2) System.out.println("------+-------+------");
        }
    }
}
