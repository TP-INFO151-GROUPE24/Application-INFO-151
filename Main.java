import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Scanner;

public class Main {
  
    public static void main(String[] args) {
        TransferService service = new TransferService();
        Wallet W1 = new Wallet("W1", "U1", "XAF", new BigDecimal("50000"));
        Wallet W2 = new Wallet("W2", "U2","XAF", new BigDecimal("0") );
        Wallet W3 = new Wallet("W3", "U2", "USD", new BigDecimal("0"));
        W3.setcommercant(true);
        service.ajouterPortefeuille(W3);
        service.ajouterPortefeuille(W2);
        service.ajouterPortefeuille(W1);
        boolean ok = service.transferer(W1, W2, new BigDecimal(10000));
        System.out.println("Transfert réussi:" +ok);
        System.out.println("Solde W1: " +W1.getsolde());
        boolean ok2 = service.transferer(W1, W2, new BigDecimal(100000));
        System.out.println("Transfert refusé: " +ok2);
        System.out.println("Solde W1: " +W1.getsolde());
        boolean ok3 = service.transfererConvertir(W1, W3, new BigDecimal("10000"));
        System.out.println("Solde W3: " +W3.getsolde());
        System.out.println("Transfer convertir: " +ok3);
        Scanner clavier = new Scanner(System.in);
        int choix = -1;
         while (choix != 0) {
        System.out.println("1. Transferer");
        System.out.println("2. Voir le solde");
        System.out.println("3. Transfert vers USD");
        System.out.println("4. Rapport du jour"); 
        System.out.println("0. Quitter");
        choix = clavier.nextInt();
        if (choix == 1){System.out.println("Montant");
            BigDecimal montant = new BigDecimal(clavier.next());
            boolean reussi = service.transferer(W1, W2, montant);
            System.out.println("Transfert reussi: " +reussi);
        }
        if (choix == 2){System.out.println("solde: " +W1.getsolde());
        System.out.println("Solde W3: " +W3.getsolde());
        }
        if (choix == 3){System.out.println("Montant");
        BigDecimal montant = new BigDecimal(clavier.next());
        boolean reussi = service.transfererConvertir(W1, W3, montant);
        System.out.println("Transfer convertir: " +reussi);

        }
        if (choix == 4){
            ReportService rapport = new ReportService();
            BigDecimal total = rapport.totalParJour(service.getlisteTransactions(), LocalDate.now());
            System.out.println("Total du jour: " +total);
        }
        if (choix == 0){System.out.println("Au revoir");
        }

        }
        
        clavier.close();
    }  

}

