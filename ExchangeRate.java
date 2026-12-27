import java.math.BigDecimal;
import java.time.LocalDateTime;

public class ExchangeRate {
    private String identifiant;
    private String deviseSource;
    private String deviseCible;
    private BigDecimal taux;
    private LocalDateTime dateEffet;
    private String modifiePar;

    public ExchangeRate(String identifiant, String deviseSource, String deviseCible, BigDecimal taux, LocalDateTime dateEffet, String modifiePar

){
        this.identifiant = identifiant;
        this.deviseSource = deviseSource;
        this.deviseCible = deviseCible;
        this.taux = taux;
        this.dateEffet = dateEffet;
        this.modifiePar

 = modifiePar

;
    } 
    
    public String getidentifiant(){
        return identifiant;
    }
    public String getdeviseSource(){
        return deviseSource;
    }
    public String getdeviseCible(){
        return deviseCible;
    }
    public BigDecimal gettaux(){
        return taux;
    }
    public void settaux(BigDecimal taux){
        this.taux = taux;
    }
    public LocalDateTime getdateEffet(){
        return  dateEffet;
    }
    public void setdateEffet(LocalDateTime dateEffet){
        this.dateEffet = dateEffet;
    }
    public String getmodifiePar

(){
        return modifiePar

;
    }
    public void setmodifiePar

(String modifiePar

){
        this.modifiePar

 = modifiePar

;
    }                                    

    
    
}
