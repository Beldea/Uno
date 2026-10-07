// Mazzo: pila in cui si aggiunge in coda (addTail) e si toglie dalla coda.
public class Mazzo extends Pila {
 
    // Per ogni colore: uno 0 e due carte per ogni valore da 1 a 12
    public void riempi() {
        for (Colori colore : Colori.values()) {
            addTail(new Carta(0, colore));
            for (int n = 1; n <= 12; n++) {
                addTail(new Carta(n, colore));
                addTail(new Carta(n, colore));
            }
        }
    }
 
    // Restituisce l'ultima carta (coda) di una pila senza rimuoverla
    public static Carta ultima(Pila p) {
        Nodo cur = p.getHead();
        if (cur == null) {
            return null;
        }
        while (cur.getNext() != null) {
            cur = cur.getNext();
        }
        return cur.getCarta();
    }
 
    // Toglie e restituisce la carta in coda (null se il mazzo è vuoto)
    public Carta pesca() {
        Carta c = ultima(this);
        if (c == null) {
            return null;
        }
        pop(c); // pop() rimuove la coda
        return c;
    }
 
    public boolean isVuoto() {
        return getHead() == null;
    }
 
    // Rimette nel mazzo tutte le carte del piatto tranne la cima, poi mescola
    public void rimescolaDa(Pila piatto) {
        int daSpostare = piatto.size() - 1;
        for (int i = 0; i < daSpostare; i++) {
            Carta c = ultima(piatto); // la carta più vecchia sta in coda
            piatto.pop(c);
            addTail(c);
        }
        shuffle();
    }
}