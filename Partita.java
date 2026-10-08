public class Partita {
    private static final int CARTE_INIZIALI = 3;
    private static final int MAX_TURNI = 10000; // protezione da partite infinite
 
    private Mazzo mazzo = new Mazzo();
    private Piatto piatto = new Piatto();
    private ListaGiocatori giocatori = new ListaGiocatori();
    private int malus = 0; // carte da pescare accumulate dalle carte 10
 
    public Partita(int numeroGiocatori) {
        mazzo.riempi();
        mazzo.shuffle();
 
        for (int i = 1; i <= numeroGiocatori; i++) {
            giocatori.aggiungi(new Giocatore(i));
        }
 
        // distribuzione: un giro di carte alla volta
        for (int k = 0; k < CARTE_INIZIALI; k++) {
            for (int i = 0; i < numeroGiocatori; i++) {
                giocatori.getCorrente().getMano().addTail(mazzo.pesca());
                giocatori.avanza();
            }
        }
 
        // prima carta sul piatto (gli effetti speciali non si applicano alla carta iniziale)
        piatto.push(mazzo.pesca());
    }
 
    private Carta pescaDalMazzo() {
        if (mazzo.isVuoto()) {
            mazzo.rimescolaDa(piatto);
        }
        return mazzo.pesca(); // può essere null se non ci sono più carte
    }
 
    private void pescaN(Giocatore g, int n) {
        for (int i = 0; i < n; i++) {
            Carta c = pescaDalMazzo();
            if (c == null) {
                System.out.println("  (nessuna carta disponibile da pescare)");
                return;
            }
            g.getMano().addTail(c);
        }
    }
 
    private void pausa() {
        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
 
    public void gioca() {
    System.out.println("Carta iniziale sul piatto: " + piatto.cima());
    System.out.println();

    for (int turno = 1; turno <= MAX_TURNI; turno++) {
        pausa();
        System.out.println("-----------------------------------------------------------");
        giocatori.stampaMani();
        System.out.println();

        Giocatore g = giocatori.getCorrente();
        Carta cima = piatto.cima();

        String testoMalus = "";
        if (malus > 0) {
            testoMalus = " || MALUS +" + malus;
        }
        System.out.println("Turno " + turno + " - Giocatore " + g.getNumeroGiocatore()
                + " (" + g.getMano().size() + " carte) || cima: " + cima
                + testoMalus);

        Carta giocata = g.getMano().rimuoviGiocabileCasuale(cima, malus > 0);

        if (giocata == null) {
            int n = 1;
            if (malus > 0) {
                n = malus;
            }
            if (n == 1) {
                System.out.println("  non può giocare, pesca 1 carta");
            } else {
                System.out.println("  non può giocare, pesca " + n + " carte");
            }
            pescaN(g, n);
            malus = 0;
            giocatori.avanza();
            continue;
        }

        piatto.push(giocata);
        System.out.println("  cala: " + giocata);

        if (g.getMano().isEmpty()) {
            System.out.println();
            System.out.println("*** Il giocatore " + g.getNumeroGiocatore() + " ha finito le carte e VINCE");
            return;
        }

        switch (giocata.getNumero()) {
            case Regole.PESCA_DUE:
                malus += 2;
                giocatori.avanza();
                break;
            case Regole.INVERTI:
                giocatori.inverti();
                if (giocatori.isOrario()) {
                    System.out.println("  il giro cambia senso (orario)");
                } else {
                    System.out.println("  il giro cambia senso (antiorario)");
                }
                giocatori.avanza();
                break;
            case Regole.SALTA:
                giocatori.avanza();
                System.out.println("  salta il giocatore " + giocatori.getCorrente().getNumeroGiocatore());
                giocatori.avanza();
                break;
            default:
                giocatori.avanza();
        }
    }
    System.out.println("Partita interrotta: raggiunto il numero massimo di turni.");
}
}