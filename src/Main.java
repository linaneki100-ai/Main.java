public class Main {
    public static void main(String[]args) {
        Vehicule veh1 = new Vehicule(
                123,
                2016,
                "23er134",
                "marque",
                "f40",
                13
        );
        System.out.println("identicationvehicule : " + veh1.identicationvehicule);
        System.out.println(" annee : " + veh1.annee);
        System.out.println("idmmatriculation : " + veh1.immatriculation);
        System.out.println("marque : " + veh1.marque);
        System.out.println("modele : " + veh1.modele);
        System.out.println("kilometrage : " + veh1.kilometrage);
    }
    Voiture Voiture = new Voiture(
                23,
                2018,
                "ABC_124",
                "Toyota",
                "Corolla",
                679,4
        );

    public class Voiture extends Vehicule{
        public int nombreportes;
        public Voiture(int identicationvehicule,int annee,String immatriculation,String marque,String modele,int kilometrage,int nombreportes) {
            super(identicationvehicule, annee, immatriculation, marque, modele, kilometrage);
            this.nombreportes = nombreportes;
        }
        public int getNombreportes() {
            return nombreportes; }
        }
    public class Moto extends Vehicule{
        public int cyclindree;
        public Moto(int identicationvehicule,int annee,String immatriculation,String marque,String modele,int kilometrage,int nombreportes) {
            super(identicationvehicule, annee, immatriculation, marque, modele, kilometrage);
            this.cyclindree = cyclindree;
        }
        public int getCyclindree() {
            return cyclindree; }
    }
    public class Velo extends Vehicule{
        public int electrique;
        public Velo(int identicationvehicule,int annee,String immatriculation,String marque,String modele,int kilometrage,int electrique) {
            super(identicationvehicule, annee, immatriculation, marque, modele, kilometrage);
            this.electrique = electrique;
        }
        public int getElectrique() {
            return electrique; }
    }
    public class Camion extends Vehicule{
        public int capacitechargement;
        public Camion(int identicationvehicule,int annee,String immatriculation,String marque,String modele,int kilometrage,int capacitechargement) {
            super(identicationvehicule, annee, immatriculation, marque, modele, kilometrage);
            this.capacitechargement = capacitechargement;
        }
        public int getcapacitechargement() {
            return capacitechargement; }
    }
}


public class Main {
    public static void main(String[]args) {
        Vehicule veh1 = new Vehicule(
                123,
                2016,
                "23er134",
                "marque",
                "f40",
                13
        );
        System.out.println("identicationvehicule : " + veh1.identicationvehicule);
        System.out.println(" annee : " + veh1.annee);
        System.out.println("idmmatriculation : " + veh1.immatriculation);
        System.out.println("marque : " + veh1.marque);
        System.out.println("modele : " + veh1.modele);
        System.out.println("kilometrage : " + veh1.kilometrage);
    }
    Voiture Voiture = new Voiture(
            23,
            2018,
            "ABC_124",
            "Toyota",
            "Corolla",
            679,4
    );

    public class Voiture extends Vehicule{
        public int nombreportes;
        public Voiture(int identicationvehicule,int annee,String immatriculation,String marque,String modele,int kilometrage,int nombreportes) {
            super(identicationvehicule, annee, immatriculation, marque, modele, kilometrage);
            this.nombreportes = nombreportes;
        }
        public int getNombreportes() {
            return nombreportes; }
    }
    public class Moto extends Vehicule{
        public int cyclindree;
        public Moto(int identicationvehicule,int annee,String immatriculation,String marque,String modele,int kilometrage,int nombreportes) {
            super(identicationvehicule, annee, immatriculation, marque, modele, kilometrage);
            this.cyclindree = cyclindree;
        }
        public int getCyclindree() {
            return cyclindree; }
    }
    public class Velo extends Vehicule{
        public int electrique;
        public Velo(int identicationvehicule,int annee,String immatriculation,String marque,String modele,int kilometrage,int electrique) {
            super(identicationvehicule, annee, immatriculation, marque, modele, kilometrage);
            this.electrique = electrique;
        }
        public int getElectrique() {
            return electrique; }
    }
    public class Camion extends Vehicule{
        public int capacitechargement;
        public Camion(int identicationvehicule,int annee,String immatriculation,String marque,String modele,int kilometrage,int capacitechargement) {
            super(identicationvehicule, annee, immatriculation, marque, modele, kilometrage);
            this.capacitechargement = capacitechargement;
        }
        public int getcapacitechargement() {
            return capacitechargement; }
    }
}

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

    public class Velo {
        public String typevelo;
        public boolean electrique;

        public Velo(String typevelo, boolean electrique){
            this.typevelo = typevelo;
            this.electrique = electrique;
        }

        public boolean isElectrique() {
            return electrique;
        }

        public void setElectrique(boolean electrique) {
            this.electrique = electrique;
        }

        public String getTypevelo() {
            return typevelo;
        }

        public void setTypevelo(String typevelo) {
            this.typevelo = typevelo;
        }

    }
    public class Voiture {
        public int nombreportes;
        public String typecarburant;

        public Voiture(int nombreportes,String typecarburant){
            this.nombreportes = nombreportes;
            this.typecarburant = typecarburant;
        }

        public int getNombreportes() {
            return nombreportes;
        }

        public void setNombreportes(int nombreportes) {
            this.nombreportes = nombreportes;
        }

        public String getTypecarburant() {
            return typecarburant;
        }

        public void setTypecarburant(String typecarburant) {
            this.typecarburant = typecarburant;
        }
    }
    public class Camion {
        public double capacitechargement;
        public int nombreessieux;

        public Camion(int nombreessieux,double capacitechargement){
            this.nombreessieux = nombreessieux;
            this.capacitechargement = capacitechargement;
        }

        public double getCapacitechargement() {
            return capacitechargement;
        }

        public void setCapacitechargement(double capacitechargement) {
            this.capacitechargement = capacitechargement;
        }

        public int getNombreessieux() {
            return nombreessieux;
        }

        public void setNombreessieux(int nombreessieux) {
            this.nombreessieux = nombreessieux;
        }
    }





