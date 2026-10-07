// Piatto: pila di carte giocate. La cima è la head (push).
public class Piatto extends Pila {
    public Carta cima() {
        if (getHead() == null) {
            return null;
        }
        return getHead().getCarta();
    }
}
 