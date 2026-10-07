import java.util.Random;
 
// Mano: lista di carte con ingresso in coda e uscita casuale.
public class Mano {
    private Nodo head;
    private Nodo tail;
    private int size;
    private Random rand = new Random();
 
    public void addTail(Carta c) {
        Nodo nuovo = new Nodo(c);
        if (tail == null) {
            head = nuovo;
            tail = nuovo;
        } else {
            nuovo.setPrev(tail);
            tail.setNext(nuovo);
            tail = nuovo;
        }
        size++;
    }
 
    public int size() {
        return size;
    }
 
    public boolean isEmpty() {
        return size == 0;
    }
 
    // Sceglie a caso una tra le carte giocabili e la rimuove dalla mano.
    // Restituisce null se nessuna carta è giocabile.
    public Carta rimuoviGiocabileCasuale(Carta cima, boolean malusAttivo) {
        int giocabili = 0;
        for (Nodo cur = head; cur != null; cur = cur.getNext()) {
            if (Regole.giocabile(cur.getCarta(), cima, malusAttivo)) {
                giocabili++;
            }
        }
        if (giocabili == 0) {
            return null;
        }
 
        int scelta = rand.nextInt(giocabili);
        for (Nodo cur = head; cur != null; cur = cur.getNext()) {
            if (Regole.giocabile(cur.getCarta(), cima, malusAttivo)) {
                if (scelta == 0) {
                    scollega(cur);
                    return cur.getCarta();
                }
                scelta--;
            }
        }
        return null; // non dovrebbe mai arrivarci
    }
 
    private void scollega(Nodo n) {
        Nodo p = n.getPrev();
        Nodo s = n.getNext();
        if (p == null) {
            head = s;
        } else {
            p.setNext(s);
        }
        if (s == null) {
            tail = p;
        } else {
            s.setPrev(p);
        }
        size--;
    }
 
    @Override
    public String toString() {
        String result = "";
        for (Nodo cur = head; cur != null; cur = cur.getNext()) {
            result += "[" + cur.getCarta().getColore() + " " + cur.getCarta().getNumero() + "]";
            if (cur.getNext() != null) {
                result += " ";
            }
        }
        return result;
    }
}