# Consegna 8 — Un computer che gioca, e chi guarda

**Scadenza: domenica 13 dicembre 2026, alle 23:59.** Conta com'è il repository a quell'ora: se i test automatici sono verdi, prendete un gettone. Questa consegna non va all'asta.

Si parte dall'Ultimate Tris del docente, cioè dalla soluzione della consegna 7: per questo il repository arriva lunedì 7 dicembre, dopo la scadenza della consegna 7. Non serve il vostro codice della consegna 7.

## Cosa c'è qui

- `src/tris/UltimateTris.java` — la soluzione del docente della consegna 7, con un metodo nuovo da scrivere: `aggiungiSpettatore`.
- `src/tris/Cronaca.java` e `src/tris/VinceOBlocca.java` — le due classi da scrivere. I contratti sono nei commenti; mancano i campi e i corpi.
- Già scritti, da leggere: `Mossa` (un record con i quattro numeri di una mossa), `Giocatore` (l'interfaccia di chi sceglie la mossa), `PrimaLibera` e `ACaso` (due giocatori computer), `Spettatore` (l'interfaccia di chi vuole essere avvisato delle mosse), `Segno`, e `src/griglia/Griglia.java` (la soluzione del docente della consegna 6).
- Due programmi da lanciare, che funzionano quando la consegna è scritta: `UltimateContro` (voi contro il computer, nel terminale) e `CentoPartite` (computer contro computer).
- `test/tris/` — i 42 test ufficiali: i 15 della consegna 7 (l'Ultimate Tris deve continuare a funzionare), 9 sugli spettatori, 9 sulla cronaca, 9 su `VinceOBlocca`; `Prove.java` contiene quello che serve ai test (giocare una lista di mosse, elencare le mosse valide).

## Cosa dovete fare

Tre cose, con i due design pattern della lezione 17.

**1. Gli spettatori dell'Ultimate Tris (osservatore).** In `UltimateTris`: un campo con la lista degli spettatori; `aggiungiSpettatore`, che aggiunge alla lista; in fondo a `gioca`, dopo la mossa, l'avviso: per ogni spettatore, nell'ordine in cui sono stati aggiunti, `mossaFatta(mossa, segno)`, con il segno di chi ha giocato (attenzione: a quel punto il turno è già passato all'altro). Come il tris della lezione 17. Il resto di `UltimateTris` non va cambiato.

**2. La cronaca (uno spettatore).** `Cronaca` realizza `Spettatore`: a ogni mossa aggiunge una riga di testo a una sua lista, più una riga per ognuna di queste cose, se succede: la mossa vince un tris piccolo; vince la partita; la fa finire pari. Una mossa può dare anche tre righe (la mossa, il tris piccolo, la partita). Non stampa niente: le righe si chiedono con `getRighe()` (qui «righe» sono righe di testo, non il numero di righe come nella `Griglia`), che restituisce una lista nuova (lezione 4): se poi la partita va avanti, la lista già presa non cambia. Il formato esatto è nel commento della classe. Per sapere se la mossa ha vinto qualcosa, la cronaca guarda la partita (la riceve nel costruttore) dopo la mossa: `getVincitore(rigaGrande, colonnaGrande)`, `getVincitore()`, `isFinita()`. Se dopo la mossa il tris piccolo dove si è giocato ha un vincitore, l'ha vinto proprio questa mossa: in un tris piccolo vinto non si gioca più (regola 3). Attenzione: la cronaca si può aggiungere anche a partita iniziata (un test lo fa), quindi non può contare sul fatto di aver visto tutte le mosse; chieda alla partita.

**3. Il computer che vince se può, altrimenti blocca (strategia).** `VinceOBlocca` realizza `Giocatore`. Fra le mosse valide (quelle per cui `isValida` è vero) sceglie, in quest'ordine: una mossa che vince la partita; se non c'è, una che vince un tris piccolo; se non c'è, una che blocca, cioè una casella dove l'avversario, se ci giocasse lui, vincerebbe quel tris piccolo; se non c'è, una mossa valida qualunque.

Potete aggiungere campi e metodi `private` di aiuto. Non cambiate le intestazioni dei metodi `public` (nome, parametri, tipo restituito) né quelle delle classi, e non toccate i test: i test ufficiali vengono comunque rimessi a ogni prova su GitHub. Non toccate nemmeno la cartella `.github`: se il file che fa partire i test viene cambiato, i test della consegna non contano.

Quello che vi serve, e a cosa fare attenzione:

- **Le mosse valide.** Quattro `for`, uno dentro l'altro (rigaGrande, colonnaGrande, riga, colonna), e `isValida`: come in `PrimaLibera` e in `ACaso`. Così non serve sapere dove si è mandati: lo sa `isValida`.
- **«Se giocassi qui, vincerei?» senza giocare.** `scegli` non deve cambiare la partita (lo dice il contratto di `Giocatore`, e un test lo controlla): niente `gioca` per provare. Si prova su una copia del tris piccolo: una `Griglia<Segno>` nuova, 3 × 3, con dentro i segni del tris piccolo (`partita.get(rigaGrande, colonnaGrande, riga, colonna)`; solo le caselle piene, perché `metti` non accetta `null`), più il segno di chi ha il turno (`partita.getTurno()`) nella casella della mossa; poi `tris()` dice chi ha fatto tris. È la domanda 15 della griglia di revisione: la `Griglia` sa già trovare un tris, non serve riscrivere le linee a mano. Per «blocca» è la stessa prova, con il segno dell'altro (`altro()`).
- **«Vincerei la partita?»** Stessa idea, un piano più su: una `Griglia<Segno>` 3 × 3 con chi ha vinto ogni tris piccolo (`getVincitore(rg, cg)`, solo dove non è `null`), più il tris piccolo che la mossa vincerebbe. Le linee sono otto, diagonali comprese: due test vincono la partita proprio sulle diagonali.
- **Più mosse buone.** Se a un passo le mosse buone sono più di una, va bene una qualunque: i test accettano tutte quelle che rispettano la regola.
- **Nei test gli spettatori sono scritti in forma corta, con una lambda**: `(mossa, segno) -> …` è uno `Spettatore` il cui `mossaFatta` fa quello che c'è dopo la freccia. La vostra `Cronaca` è una classe normale, perché tiene le sue righe.
- **Uno spettatore guarda, non gioca**: il contratto di `Spettatore` promette che `mossaFatta` non chiama `gioca` (lezione 17, slide 8).
- **Un oggetto, tante chiamate.** Lo stesso `VinceOBlocca` può scegliere tante volte, anche in partite diverse (un test lo fa): niente campi che si ricordano le mosse di prima. E ogni partita ha i suoi spettatori: la lista è un campo normale, non `static` (un campo `static` sarebbe uno solo per tutte le partite, come le costanti `static final`; un test gioca due partite insieme).
- **Le eccezioni** (lezione 7): `aggiungiSpettatore(null)` lancia `IllegalArgumentException`.

## Un ordine possibile

1. Gli spettatori in `UltimateTris`: 24 test verdi su 42.
2. La `Cronaca`: 33.
3. `VinceOBlocca`: 42.

Si può anche cominciare da `VinceOBlocca`: i suoi 9 test passano anche prima degli spettatori (con il modello così com'è più `VinceOBlocca`, 24 verdi). Uno di loro controlla che `scegli` non giochi: guarda le caselle e il turno prima e dopo, e aggiunge uno spettatore che non deve sentire niente. Finché `aggiungiSpettatore` è vuoto, lo spettatore non viene mai avvisato, e restano le caselle e il turno.

## Come si prova

**In VS Code** (lezione 5): barra **Testing**, il triangolo. Con il modello così com'è, 15 verdi (quelli della consegna 7) e 27 rossi: è normale all'inizio. Il debugger funziona anche qui.

**Su GitHub**: a ogni `git push` GitHub lancia i test; il risultato accanto all'ultimo commit e nella scheda **Actions**.

**Giocando**: `UltimateContro`, con «Run» sopra `main`: voi siete X; a ogni mossa quattro numeri da 0 a 2 (tris piccolo, poi casella), per esempio `1 1 0 2` e Invio; alla fine la cronaca. Il computer è `VinceOBlocca`: per cambiarlo basta una riga, quella con `new VinceOBlocca()`. **`CentoPartite`**: cento partite per ogni coppia di computer, cinquanta con X a uno e cinquanta all'altro. Con la soluzione del docente: `VinceOBlocca` contro `PrimaLibera` 50 vinte, 0 perse, 50 pari; contro `ACaso` 75 vinte, 24 perse, 1 pari. La vostra può dare numeri diversi, se a parità sceglie un'altra mossa.

## Come si consegna

Con git: `git add`, `git commit -m "…"`, `git push` (oppure Source Control in VS Code: messaggio, Commit, Sync Changes). Se git non funziona, dalla pagina web del repository: aprite il file, la matita in alto a destra («Edit this file»), incollate il codice, poi «Commit changes».

## L'invito

Il repository vi arriva con un invito di GitHub, per email (o dalla campanella delle notifiche su GitHub). Va accettato entro 7 giorni. Senza invito, scrivete al docente su Teams.
