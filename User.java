import java.time.LocalDateTime;

public class User {
    private String identifiant;
    private String nomComplet;
    private String nomDUtilisateur;
    private String motsDePass;
    private LocalDateTime dateDeCreation;
    private String statut;
    private String role;

    public User(String identifiant, String nomComplet, String nomDUtilisateur, String motsDePass, LocalDateTime dateDeCreation, String statut, String role){
        this.identifiant = identifiant;
        this.nomComplet = nomComplet;
        this.nomDUtilisateur = nomDUtilisateur;
        this.motsDePass = motsDePass;
        this.dateDeCreation = dateDeCreation;
        this.statut = statut; 
        this.role = role;
    }

    public String getidentifiant(){
        return identifiant;
    }        
    public String getnomComplet(){
        return nomComplet;
    }
    public void setnomComplet(String nomComplet){
        this.nomComplet = nomComplet;
    }
    public String getnomDUtilisateur(){
        return nomDUtilisateur;
    }            
    public void setnomDUtilisateur(String nomDUtilisateur){
        this.nomDUtilisateur = nomDUtilisateur;
    }
    public String getmotsDePass(){
        return motsDePass;
    }
    public void setmotsDePass(String motsDePass){
        this.motsDePass = motsDePass;
    }
    public LocalDateTime getdateDeCreation(){
        return dateDeCreation;
    }
    public String getstatut(){
        return statut;
    }
    public void setstatut(String statut){
        this.statut = statut;        
    }
    public String getrole(){
        return role;
    }        
}    

