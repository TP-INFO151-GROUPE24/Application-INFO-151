import java.math.BigDecimal;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import java.math.RoundingMode;


public class TransferServiceTest {
    @Test
    public void testTransfertConverti(){
        Wallet expediteur = new Wallet("W1", "U1", "XAF", new BigDecimal("50000"));
        Wallet destinataire = new Wallet("W3", "U2", "USD", new BigDecimal("0"));
        TransferService service = new TransferService();
        service.ajouterPortefeuille(expediteur);
        service.ajouterPortefeuille(destinataire);
        destinataire.setcommercant(true);
        service.transfererConvertir(expediteur, destinataire, new  BigDecimal("6000"));
        assertEquals(new BigDecimal("9.90"), destinataire.getsolde().setScale(2,RoundingMode.HALF_UP)); 
    }
}
