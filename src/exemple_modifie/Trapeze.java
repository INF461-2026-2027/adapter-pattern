package exemple_modifie;

public class Trapeze {
    private float grandeBase;
    private float petiteBase;
    private float hauteur;
    private float cote1;
    private float cote2;

    public Trapeze(float grandeBase, float petiteBase, float hauteur, float cote1, float cote2) {
        this.grandeBase = grandeBase;
        this.petiteBase = petiteBase;
        this.hauteur = hauteur;
        this.cote1 = cote1;
        this.cote2 = cote2;
    }

    public float aireTrapeze() {
        return ((grandeBase + petiteBase) * hauteur) / 2f;
    }

    public float perimetreTrapeze() {
        return grandeBase + petiteBase + cote1 + cote2;
    }
}