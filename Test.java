public class Test{
    public static void main(String[] args) {
        Carta a = new Carta(3, Colori.Rosso);
        Carta b = new Carta(1, Colori.Blu);
        Carta c = new Carta(7, Colori.Giallo);
        Carta d = new Carta(4, Colori.Rosso);
        System.out.println(a);
        System.out.println(b);
        System.out.println(c);
        Pila pila = new Pila();
        pila.push(a);
        pila.push(b);
        pila.push(c);
        System.out.println(pila);
        System.out.println(pila.pop(a));
        System.out.println(pila);
        pila.size();
        System.out.println(pila.size());
        pila.insert(pila.size(), d);
        System.out.println(pila.toString());
        System.out.println(pila.size());
        pila.shuffle();
        System.out.println(pila);
    }
}