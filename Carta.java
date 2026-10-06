public class Carta{

    private int numero;
    private Colori colore;

    public Carta(int numero, Colori colore){
        this.numero = numero;
        this.colore = colore;
    }
    public int getNumero(){
        return this.numero;
    }
    public void setNumero(int numero){
        this.numero = numero;
    }

    public Colori getColore(){
        return this.colore;
    }
    public void setColore(Colori colore){
        this.colore = colore;
    }

    @Override 
    public String toString(){
        return "colore " +getColore() + ", numero " + getNumero();
    }
}