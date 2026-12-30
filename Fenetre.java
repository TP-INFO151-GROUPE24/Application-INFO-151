import java.awt.*;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class Fenetre extends JFrame {
    private final TransferService service = new TransferService();
    private final Wallet w1 = new Wallet("W1", "U1", "XAF", new BigDecimal("50000"));
    private final Wallet w2 = new Wallet("W2", "U2", "XAF", BigDecimal.ZERO);
    private final Wallet w3 = new Wallet("W3", "U2", "USD", BigDecimal.ZERO);

    private final Wallet w4 = new Wallet("W4", "U3", "EUR", BigDecimal.ZERO);

    private final JLabel soldeW4 = new JLabel();
    private final JLabel soldeW1 = new JLabel();
    private final JLabel soldeW2 = new JLabel();
    private final JLabel soldeW3 = new JLabel();
    private final JLabel totalJour = new JLabel();
    private final JTextField champMontant = new JTextField(12);
    private final JComboBox<String> choixDestinataire =
            new JComboBox<>(new String[]{"W2 (XAF)", "W3 (USD, commerçant)", "W4 (EUR)"});
    private final DefaultTableModel historique = new DefaultTableModel(
            new String[]{"Heure", "Envoyé (XAF)", "Débité (XAF)", "Reçu", "Devise", "Statut"}, 0) {
        @Override
        public boolean isCellEditable(int ligne, int colonne) {
            return false;
        }
    };

    public Fenetre() {
        super("Portefeuille électronique multidevise");
        service.ajouterPortefeuille(w1);
        service.ajouterPortefeuille(w2);
        service.ajouterPortefeuille(w3);
        service.ajouterPortefeuille(w4);
        w3.setcommercant(true);

        JPanel soldes = new JPanel(new GridLayout(1, 4, 12, 0));
        soldes.add(carte("Mon portefeuille (W1)", soldeW1));
        soldes.add(carte("Destinataire W2", soldeW2));
        soldes.add(carte("Commerçant W3", soldeW3));
        soldes.add(carte("Destinataire W4", soldeW4));

        JButton envoyer = new JButton("Envoyer");
        envoyer.addActionListener(e -> envoyer());
        getRootPane().setDefaultButton(envoyer);

        JPanel formulaire = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        formulaire.add(new JLabel("Montant en XAF"));
        formulaire.add(champMontant);
        formulaire.add(new JLabel("vers"));
        formulaire.add(choixDestinataire);
        formulaire.add(envoyer);

        JPanel haut = new JPanel(new BorderLayout(0, 16));
        haut.add(soldes, BorderLayout.NORTH);
        haut.add(formulaire, BorderLayout.SOUTH);

        JTable tableau = new JTable(historique);
        tableau.setRowHeight(24);

        JPanel contenu = new JPanel(new BorderLayout(0, 16));
        contenu.setBorder(BorderFactory.createEmptyBorder(16, 16, 16, 16));
        contenu.add(haut, BorderLayout.NORTH);
        contenu.add(new JScrollPane(tableau), BorderLayout.CENTER);
        contenu.add(totalJour, BorderLayout.SOUTH);

        setContentPane(contenu);
        actualiser();
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(760, 460);
        setLocationRelativeTo(null);
    }

    private JPanel carte(String titre, JLabel solde) {
        solde.setFont(solde.getFont().deriveFont(Font.BOLD, 20f));
        JPanel carte = new JPanel(new BorderLayout());
        carte.setBorder(BorderFactory.createTitledBorder(titre));
        carte.add(solde, BorderLayout.CENTER);
        return carte;
    }

    private void envoyer() {
        BigDecimal montant;
        try {
            // Le XAF n'a pas de centimes : un montant avec virgule est refusé
            montant = new BigDecimal(champMontant.getText().replace(" ", ""))
                    .setScale(0, RoundingMode.UNNECESSARY);
        } catch (NumberFormatException | ArithmeticException ex) {
            erreur("Saisissez un nombre entier, par exemple 6000.");
            return;
        }
        if (montant.signum() <= 0) {
            erreur("Le montant doit être supérieur à zéro.");
            return;
        }

        FeeCalculator calculateur = new FeeCalculator();
        BigDecimal frais = calculateur.calculerFrais(montant);
        BigDecimal taxe = calculateur.calculerTaxe(frais);
        BigDecimal total = montant.add(frais).add(taxe);

        total = total.setScale(0, RoundingMode.HALF_UP);

        String message = "Montant : " + texte(montant) + " XAF\nFrais : " + texte(frais)
                + " XAF\nTaxe : " + texte(taxe) + " XAF\nTotal débité : " + texte(total) + " XAF";
        int reponse = JOptionPane.showConfirmDialog(this, message,
                "Confirmer le transfert", JOptionPane.OK_CANCEL_OPTION);
        if (reponse != JOptionPane.OK_OPTION) {
            return;
        }

        Wallet[] destinataires = {w2, w3, w4};
        boolean reussi = service.transferer(w1, destinataires[choixDestinataire.getSelectedIndex()], montant);
        if (!reussi) {
            erreur("Transfert refusé : solde insuffisant ou montant trop petit.");
            return;
        }
        champMontant.setText("");
        actualiser();
    }

    private void actualiser() {
        soldeW1.setText(texte(w1.getsolde()) + " XAF");
        soldeW2.setText(texte(w2.getsolde()) + " XAF");
        soldeW3.setText(w3.getsolde().setScale(2, RoundingMode.HALF_UP) + " USD");

        soldeW4.setText(w4.getsolde().setScale(2, RoundingMode.HALF_UP) + " EUR");

        historique.setRowCount(0);
        DateTimeFormatter heure = DateTimeFormatter.ofPattern("HH:mm:ss");
        for (Transaction t : service.getlisteTransactions()) {
            historique.addRow(new Object[]{
                t.getdateCreation().format(heure),
                texte(t.getmontantSource()),
                texte(t.getdebitExpediteur()),
                texte(t.getcreditDestinataire()),
                t.deviseCible(),
                t.getstatut()
            });
        }

        BigDecimal total = new ReportService()
                .totalParJour(service.getlisteTransactions(), LocalDate.now());
        totalJour.setText("Total envoyé aujourd'hui : " + texte(total) + " XAF");
    }

    private String texte(BigDecimal valeur) {
        return valeur.stripTrailingZeros().toPlainString();
    }

    private void erreur(String message) {
        JOptionPane.showMessageDialog(this, message, "Erreur", JOptionPane.ERROR_MESSAGE);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Fenetre().setVisible(true));
    }
}

