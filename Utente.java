public class Utente{

    private String nome;
    private String cognome;

    private String codiceFiscale;

    public Utente(String nome, String cognome){
        this.nome = nome;
        this.cognome = cognome;
    }

    public String creaCodiceFiscale(){
        // Implementazione semplice del codice fiscale
        return this.nome + this.cognome;
    }
}