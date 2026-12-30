import java.math.BigDecimal;

public class Wallet {
    private String identifiant;
    private String identifiantUtilisateur;
    private String codeDevise;
    private BigDecimal solde;
    private boolean commercant;

    public Wallet(String identifiant, String identifiantUtilisateur, String codeDevise, BigDecimal solde){
        this.identifiant = identifiant;
        this.identifiantUtilisateur = identifiantUtilisateur;
        this.codeDevise = codeDevise;
        this.solde = solde;

    }
    
    public String getidentifiant(){
        return identifiant;
    }
    public String getidentifiantUtilisateur(){
        return identifiantUtilisateur;
    }
    public String getcodeDevise(){
        return codeDevise;
    }
    public BigDecimal getsolde(){
        return solde;
    }
    public boolean depot(BigDecimal montant){
        if(montant.compareTo(BigDecimal.ZERO) <= 0){
            return false;
        }    
        solde = solde.add(montant);
        return true;
    }
    public boolean retrait(BigDecimal montant){
        if(montant.compareTo(BigDecimal.ZERO) <= 0){
            return false;
        }
        if(montant.compareTo(solde) > 0){
            return false;
        }
        
        solde = solde.subtract(montant);
        return true;
    }
        public boolean estCommercant(){
            return commercant;
        }
        public void setcommercant(boolean commercant){
            this.commercant = commercant;
        }    


}
