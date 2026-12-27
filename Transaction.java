import java.math.BigDecimal;
import java.time.LocalDateTime;

public class Transaction {
   private String identifiant;
   private String identifiantExpediteur;
   private String identifiantDestinataire;
   private String typeTransaction;
   private BigDecimal montantSource;
   private String deviseSource;
   private BigDecimal montantCible;
   private String deviseCible;
   private BigDecimal tauxChangeUtilise;
   private BigDecimal fraisProportionnels;
   private BigDecimal fraisFixes;
   private BigDecimal fraisTotaux;
   private BigDecimal tauxTaxe;
   private BigDecimal montantTaxe;
   private BigDecimal tauxCommission;
   private BigDecimal montantCommission;
   private BigDecimal debitExpediteur;
   private  BigDecimal creditDestinataire;
   private String statut;
   private LocalDateTime dateCreation;

   public Transaction(String identifiant, String identifiantExpediteur, String identifiantDestinataire, String typeTransaction, BigDecimal montantSource, String deviseSource, BigDecimal montantCible, String deviseCible, BigDecimal tauxChangeUtilise, BigDecimal fraisProportionnels, BigDecimal fraisFixes, BigDecimal fraisTotaux, BigDecimal tauxTaxe, BigDecimal montantTaxe, BigDecimal tauxCommissiont, BigDecimal montantCommission, BigDecimal debitExpediteur, BigDecimal creditDestinataire, String statut, LocalDateTime dateCreation){
    this.identifiant = identifiant;
    this.identifiantExpediteur = identifiantExpediteur;
    this.identifiantDestinataire = identifiantDestinataire;
    this.typeTransaction = typeTransaction;
    this.montantSource = montantSource;
    this.deviseSource = deviseSource;
    this.montantCible = montantCible;
    this.deviseCible = deviseCible;
    this.tauxChangeUtilise = tauxChangeUtilise;
    this.fraisProportionnels = fraisProportionnels;
    this.fraisFixes = fraisFixes;
    this.fraisTotaux = fraisTotaux;
    this.tauxTaxe = tauxTaxe;
    this.montantTaxe = montantTaxe;
    this.tauxCommission = tauxCommissiont;
    this.montantCommission = montantCommission;
    this.debitExpediteur = debitExpediteur;
    this.creditDestinataire = creditDestinataire;
    this.statut = statut;
    this.dateCreation = dateCreation;
    }

    public String getidentifiant(){
        return identifiant;
    }
    public String getidentifiantExpediteur(){
        return identifiantExpediteur;
    }
    public String getidentifiantDestinataire(){
        return identifiantDestinataire;
    }
    public String gettypeTransaction(){
        return typeTransaction;
    }
    public BigDecimal getmontantSource(){
        return montantSource;
    }
    public String getdeviseSource(){
        return deviseSource;
    }
    public BigDecimal getmontantCible(){
        return montantCible;
    }
    public String deviseCible(){
        return deviseCible;
    }
    public BigDecimal gettauxChangeUtilise(){
        return tauxChangeUtilise;
    }
    public BigDecimal fraisProportionnels(){
        return fraisProportionnels;
    }
    public BigDecimal getfraisFixes(){
        return fraisFixes; 
    }
    public BigDecimal fraisTotaux(){
        return fraisTotaux;
    }
    public BigDecimal gettauxTaxe(){
        return tauxTaxe;
    }
    public BigDecimal getmontantTaxe(){
        return montantTaxe;
    }
    public BigDecimal gettauxCommission(){
        return tauxCommission;
    }
    public BigDecimal getmontantCommission(){
        return montantCommission;
    }
    public BigDecimal getdebitExpediteur(){
        return debitExpediteur;
    }
    public BigDecimal getcreditDestinataire(){
        return creditDestinataire;
    }
    public String getstatut(){
        return statut;
    }
    public LocalDateTime getdateCreation(){
        return dateCreation;
    }                                                                               
    
}
