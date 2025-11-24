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
