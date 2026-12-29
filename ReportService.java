import java.math.BigDecimal;
import java.util.ArrayList;
import java.time.LocalDate;

public class ReportService {
    public BigDecimal totalParJour(ArrayList<Transaction> liste, LocalDate jour) {
        BigDecimal total = BigDecimal.ZERO;
        for (Transaction t : liste) {
            if (t.getdateCreation().toLocalDate().equals(jour)) {
                total = total.add(t.getmontantSource());
            }
        }
        return total;
    }
    public BigDecimal totalParMois(ArrayList<Transaction> liste, int mois, int annee) {
        BigDecimal total = BigDecimal.ZERO;
        for (Transaction t : liste) {
            if (t.getdateCreation().getMonthValue() == mois && t.getdateCreation().getYear() == annee) {
                total = total.add(t.getmontantSource());
            }
        }
        return total;
    }
}