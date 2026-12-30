import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.UUID;

public class TransferService {
    // Convention : taux = nombre de XAF pour 1 unité de la devise
    private ExchangeRate tauxUsd = new ExchangeRate("T1", "USD", "XAF", new BigDecimal("600"), LocalDateTime.now(), "admin");
    private ExchangeRate tauxEur = new ExchangeRate("T2", "EUR", "XAF", new BigDecimal("655.957"), LocalDateTime.now(), "admin");

    private ArrayList<Wallet> listePortefeuilles = new ArrayList<>();
    private ArrayList<Transaction> listeTransactions = new ArrayList<>();

    public void ajouterPortefeuille(Wallet portefeuille){
        listePortefeuilles.add(portefeuille);
    }
    public ArrayList<Transaction> getlisteTransactions(){
        return listeTransactions;
    }
    public boolean transferer(Wallet expediteur, Wallet destinataire, BigDecimal montant){
        return executer(expediteur, destinataire, montant);
    }
    public boolean transfererConvertir(Wallet expediteur, Wallet destinataire, BigDecimal montant){
        return executer(expediteur, destinataire, montant);
    }

    private boolean executer(Wallet expediteur, Wallet destinataire, BigDecimal montant){
        // Montant positif, sans centimes, envoyé depuis un portefeuille XAF
        if (montant.signum() <= 0 || montant.stripTrailingZeros().scale() > 0) {
            return false;
        }
        if (!expediteur.getcodeDevise().equals("XAF")) {
            return false;
        }

        BigDecimal taux;
        int decimales = 2;
        String devise = destinataire.getcodeDevise();
        if (devise.equals("XAF")) {
            taux = BigDecimal.ONE;
            decimales = 0;
        } else if (devise.equals("USD")) {
            taux = tauxUsd.gettaux();
        } else if (devise.equals("EUR")) {
            taux = tauxEur.gettaux();
        } else {
            return false;
        }

        FeeCalculator calculateur = new FeeCalculator();
        BigDecimal frais = calculateur.calculerFrais(montant);
        BigDecimal taxe = calculateur.calculerTaxe(frais);
        // Arrondi au règlement : le XAF n'a pas de centimes
        BigDecimal total = montant.add(frais).add(taxe).setScale(0, RoundingMode.HALF_UP);

        BigDecimal converti = new CurrencyConverter().convertir(montant, taux);

        // Commission seulement si le destinataire est un commerçant
        BigDecimal tauxCommission = BigDecimal.ZERO;
        BigDecimal commission = BigDecimal.ZERO;
        if (destinataire.estCommercant()) {
            tauxCommission = new BigDecimal("0.01");
            commission = calculateur.calculerCommission(converti);
        }
        BigDecimal credit = converti.subtract(commission).setScale(decimales, RoundingMode.HALF_UP);

        if (credit.signum() <= 0 || expediteur.getsolde().compareTo(total) < 0) {
            return false;
        }
        expediteur.retrait(total);
        destinataire.depot(credit);

        BigDecimal fraisFixes = new BigDecimal("100");
        listeTransactions.add(new Transaction(UUID.randomUUID().toString(),
            expediteur.getidentifiantUtilisateur(), destinataire.getidentifiantUtilisateur(), "TRANSFERT",
            montant, expediteur.getcodeDevise(),
            converti.setScale(decimales, RoundingMode.HALF_UP), devise,
            taux, frais.subtract(fraisFixes), fraisFixes, frais,
            new BigDecimal("0.1925"), taxe,
            tauxCommission, commission,
            total, credit, "REUSSIE", LocalDateTime.now()));
        return true;
    }
}