public class Vehicule  {
    public int identicationvehicule;
    public int annee;
    public String immatriculation;
    public String marque;
    public String modele;
    public int kilometrage;

    public Vehicule(int identicationvehicule,int annee,String immatriculation,String marque,String modele,int kilometrage){
        this.identicationvehicule = identicationvehicule;
        this.annee =annee;
        this.immatriculation = immatriculation;
        this.marque = marque;
        this.modele = modele;
        this.kilometrage = kilometrage;
    }

   public int getIdenticationvehicule(){
        return identicationvehicule;
   }
    public void setIdenticationvehicule(int identicationvehicule) {
        this.identicationvehicule = identicationvehicule;
    }

    public String getImmatriculation() {
        return immatriculation;
    }

    public void setImmatriculation(String immatriculation) {
        this.immatriculation = immatriculation;
    }

    public String getMarque() {
        return marque;
    }

    public void setMarque(String marque) {
        this.marque = marque;
    }

    public String getModele() {
        return modele;
    }

    public void setModele(String modele) {
        this.modele = modele;
    }

    public int getAnnee() {
        return annee;
    }

    public void setAnnee(int annee) {
        this.annee = annee;
    }

    public int getKilometrage() {
        return kilometrage;
    }

    public void setKilometrage(int kilometrage) {
        this.kilometrage = kilometrage;
    }
}


