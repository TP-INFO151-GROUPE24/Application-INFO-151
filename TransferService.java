import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.UUID;

 
public class TransferService {
    ExchangeRate tauxUsd = new ExchangeRate("T1", "USD", "XAF", new BigDecimal("600"), LocalDateTime.now(), "admin");
    public void ajouterPortefeuille(Wallet portefeuille){
        listePortefeuilles.add(portefeuille);
    }    
    private ArrayList<Wallet> listePortefeuilles = new ArrayList<>();
    private ArrayList<Transaction> listeTransactions = new ArrayList<>();

    public boolean transferer(Wallet expediteur, Wallet destinataire, BigDecimal montant) {
        FeeCalculator calculateur = new FeeCalculator();
        BigDecimal frais = calculateur.calculerFrais(montant);
        BigDecimal taxe = calculateur.calculerTaxe(frais);
        BigDecimal total = montant.add(frais).add(taxe);

        if (montant.compareTo(BigDecimal.ZERO) <= 0) {
            return false;
        }
        if (expediteur.getsolde().compareTo(total) < 0) {
            return false;
        }
        expediteur.retrait(total);
        destinataire.depot(montant);
        Transaction nouvelle = new Transaction(UUID.randomUUID().toString(),
expediteur.getidentifiantUtilisateur(),
destinataire.getidentifiantUtilisateur() ,"TRANSFERT",
montant,
expediteur.getcodeDevise(),
montant,
destinataire.getcodeDevise(),BigDecimal.ONE,
frais,
BigDecimal.ZERO,
frais,
new BigDecimal("0.1925"),
taxe,
BigDecimal.ZERO,
BigDecimal.ZERO,
total,
montant,
"REUSSIE",
LocalDateTime.now()
);
        listeTransactions.add(nouvelle);       
        return true;
    }  
    public boolean transfererConvertir(Wallet expediteur, Wallet destinataire, BigDecimal montant){
        FeeCalculator calculateur = new FeeCalculator();
        BigDecimal frais = calculateur.calculerFrais(montant);
        BigDecimal taxe = calculateur.calculerTaxe(frais);
        BigDecimal total = montant.add(frais).add(taxe);
        CurrencyConverter convertisseur = new CurrencyConverter();
        BigDecimal montantConvertir = convertisseur.convertir(montant, tauxUsd.gettaux());
        if (montant.compareTo(BigDecimal.ZERO) <= 0) {
            return false;
        }
        if (expediteur.getsolde().compareTo(total) < 0) {
            return false;
        }

        expediteur.retrait(total);
        destinataire.depot(montantConvertir.setScale( 2, RoundingMode.HALF_UP));
        Transaction nouvelle = new Transaction(UUID.randomUUID().toString(),
expediteur.getidentifiantUtilisateur(),
destinataire.getidentifiantUtilisateur() ,"TRANSFERT", montant,
expediteur.getcodeDevise(), montantConvertir.setScale(2, RoundingMode.HALF_UP),
destinataire.getcodeDevise(),tauxUsd.gettaux(), frais, BigDecimal.ZERO, frais,
new BigDecimal("0.1925"), taxe,
BigDecimal.ZERO,
BigDecimal.ZERO, total, montantConvertir.setScale(2, RoundingMode.HALF_UP), "REUSSI", LocalDateTime.now());
        listeTransactions.add(nouvelle);
        return true;       

    }
}      


 
    

