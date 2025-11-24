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
