public class Giocatore {
    private int quantitaCarte;
    private int numeroGiocatore;
    private Mano mano; 
 
    public Giocatore(int numeroGiocatore){
        this.quantitaCarte = 3;
        this.numeroGiocatore = numeroGiocatore;
        this.mano = new Mano(); 
    }
 

    public int getNumeroGiocatore(){
        return this.numeroGiocatore;
    }
 

    public Mano getMano(){
        return this.mano;
    }
 
    public void Mano(Colori colore){
 
    }
}
 