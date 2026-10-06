public class Nodo {
    private Carta carta;
    private Nodo next;
    private Nodo prev;

    public Nodo(Carta carta) {
        this.carta = carta;
        this.next = null;
    }

    public Carta getCarta() {
        return carta;
    }
    
    public void setCarta(Carta carta) {
        this.carta = carta;
    }

    public Nodo getNext() {
        return next;
    }

    public void setNext(Nodo next) {
        this.next = next;
    }

    public Nodo getPrev() {
        return prev;
    }

    public void setPrev(Nodo prev) {
        this.prev = prev;
    }
}
