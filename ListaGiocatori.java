// Lista circolare bidirezionale: l'ultimo punta alla testa e viceversa.
public class ListaGiocatori {
    private NodoGiocatore head;
    private NodoGiocatore tail;
    private NodoGiocatore corrente;
    private boolean orario = true;
 
    public void aggiungi(Giocatore g) {
        NodoGiocatore nuovo = new NodoGiocatore(g);
        if (head == null) {
            head = nuovo;
            tail = nuovo;
            nuovo.setNext(nuovo);
            nuovo.setPrev(nuovo);
            corrente = nuovo;
        } else {
            nuovo.setPrev(tail);
            nuovo.setNext(head);
            tail.setNext(nuovo);
            head.setPrev(nuovo);
            tail = nuovo;
        }
    }
 
    public Giocatore getCorrente() {
        return corrente.getGiocatore();
    }
 
    public void avanza() {
    if (orario) {
        corrente = corrente.getNext();
    } else {
        corrente = corrente.getPrev();
    }
}
 
    public void inverti() {
        orario = !orario;
    }
 
    // Stampa la mano di tutti i giocatori (un giro completo, partendo dalla testa)
    public void stampaMani() {
        if (head == null) {
            return;
        }
        NodoGiocatore cur = head;
        do {
            Giocatore g = cur.getGiocatore();
            String segno = "  ";
            if (cur == corrente) {
                segno = "> ";
            }
            System.out.println(segno + "Giocatore " + g.getNumeroGiocatore() + ": " + g.getMano());
            cur = cur.getNext();
        } while (cur != head);
    }
 
    public boolean isOrario() {
        return orario;
    }
}