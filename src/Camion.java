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
