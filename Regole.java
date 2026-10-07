public class Regole {
    public static final int PESCA_DUE = 10;
    public static final int INVERTI = 11;
    public static final int SALTA = 12;
 
    // Una carta è giocabile se ha stesso numero o stesso colore della cima del piatto.
    // Se c'è un malus attivo, si può rispondere solo con un'altra carta 10.
    public static boolean giocabile(Carta c, Carta cima, boolean malusAttivo) {
        if (malusAttivo) {
            return c.getNumero() == PESCA_DUE;
        }
        return c.getNumero() == cima.getNumero() || c.getColore() == cima.getColore();
    }
}