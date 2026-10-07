public class NodoGiocatore {
    private Giocatore giocatore;
    private NodoGiocatore next;
    private NodoGiocatore prev;
 
    public NodoGiocatore(Giocatore giocatore) {
        this.giocatore = giocatore;
    }
 
    public Giocatore getGiocatore() { 
        return giocatore;
    }

    public NodoGiocatore getNext() { 
        return next; 
    }

    public void setNext(NodoGiocatore next) { 
        this.next = next; 
    }

    public NodoGiocatore getPrev() { 
        return prev; 
    }
    
    public void setPrev(NodoGiocatore prev) { 
        this.prev = prev; 
    }
}
 