import java.math.BigDecimal;
import java.math.RoundingMode;

public class CurrencyConverter {
    
    public BigDecimal convertir(BigDecimal montant, BigDecimal taux){
        return montant.divide(taux, 10, RoundingMode.HALF_UP);
    }    
    public BigDecimal convertirInverse(BigDecimal montant, BigDecimal taux){
        return montant.multiply(taux).setScale(10, RoundingMode.HALF_UP);
    }    

}
