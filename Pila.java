import java.util.Random;

public class Pila {

    private Nodo head;
    private Nodo tail;

    public Pila() {
        head = null;
        tail = null;
    }

    public Nodo getHead(){
        return this.head;
    }

    public void addTail(Carta c){
        Nodo nuovo = new Nodo(c);

        if (tail == null) {
            // se la lista è vuota il nuovo elemento è sia head che tail
            head = nuovo;
            tail = nuovo;
            return;
        }

        nuovo.setPrev(tail);   // nuovo punta indietro alla vecchia tail
        tail.setNext(nuovo);   // la vecchia tail punta avanti a nuovo
        tail = nuovo;          // nuovo diventa la tail
    }

    // Metodo di esempio per aggiungere una carta in cima alla pila
    public void push(Carta nuovaCarta) {
        Nodo nuovoNodo = new Nodo(nuovaCarta);
        if (head == null) {
            head = nuovoNodo;
            tail = nuovoNodo;
            
        } else {
            nuovoNodo.setNext(head);
            head.setPrev(nuovoNodo);
            head = nuovoNodo;
        }
    }
    
    public Carta pop(Carta cartaMazzo){
        Carta nuovo = new Carta(cartaMazzo.getNumero(), cartaMazzo.getColore());
        
        if (tail == null) {
            System.out.println("La lista è vuota");
            return null;
        }

        tail = tail.getPrev();

        if (tail == null) {
            // era l'unico elemento
            head = null;
        } else {
            tail.setNext(null);
        }   
        return nuovo;

    }

    protected void insert(int index, Carta c){
        int size = size();

        if (index < 0) {
            System.out.println("Indice non valido");
            return;
        }

        if (index == 0) {
            push(c);
            return;
        }

        if (index >= size) {
            addTail(c);
            return;
        }

        // cerco l'elemento che si trova in posizione index
        Nodo succ = head;

        for (int i = 0; i < index; i++) {
            succ = succ.getNext();
        }

        // l'elemento precedente a succ
        Nodo pred = succ.getPrev();

        Nodo nuovo = new Nodo(c);

        nuovo.setPrev(pred);
        nuovo.setNext(succ);

        pred.setNext(nuovo);
        succ.setPrev(nuovo);
    }

     public int size() {
        int count = 0;
        Nodo cur = head;

        while (cur != null) {
            count++;
            cur = cur.getNext();
        }

        return count;
    }
        
    public void shuffle() {
        int n = this.size();
        if (n <= 1) {
            return; // Impossibile mescolare
        }

        // Copia i riferimenti alle carte in un array temporaneo
        Carta[] carte = new Carta[n];
        Nodo cur = this.getHead();
        int index = 0;

        while (cur != null) {
            carte[index] = cur.getCarta();
            cur = cur.getNext();
            index++;
        }

        //mescola
        Random rand = new Random();
        for (int i = n - 1; i > 0; i--) {
            int j = rand.nextInt(i + 1); // Indice casuale tra 0 e i

            // Scambio
            Carta temp = carte[i];
            carte[i] = carte[j];
            carte[j] = temp;
        }

        // Reinserisce le carte mescolate
        cur = this.getHead();
        index = 0;
        while (cur != null) {
            cur.setCarta(carte[index]);
            cur = cur.getNext();
            index++;
        }
    }

    @Override
    public String toString() {
        String result = "";
        Nodo cur = head;
 
        while (cur != null) {
            Carta c = cur.getCarta();
            result += " c:" + c.getColore() + " n:" + c.getNumero(); 
 
            if (cur.getNext() != null) {
                result += " , ";
            }
 
            cur = cur.getNext(); 
        }
 
        return result;
    }
}