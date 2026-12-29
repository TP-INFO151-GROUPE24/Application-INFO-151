import java.math.BigDecimal;

public class FeeCalculator {
    private static final BigDecimal TAUX_FRAIS = new BigDecimal("0.025");
    private static final BigDecimal FRAIS_FIXES = new BigDecimal("100");
    private static final BigDecimal TAUX_TAXE = new BigDecimal("0.1925");
    private static final BigDecimal TAUX_COMMISSION = new BigDecimal("0.01");

    public BigDecimal calculerFrais(BigDecimal montant) {
        return montant.multiply(TAUX_FRAIS).add(FRAIS_FIXES);
    }
    public BigDecimal calculerTaxe(BigDecimal frais) {
        return frais.multiply(TAUX_TAXE);
    }
    public BigDecimal calculerCommission(BigDecimal montant) {
        return montant.multiply(TAUX_COMMISSION);
    }
}


