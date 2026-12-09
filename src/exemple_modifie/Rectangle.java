package exemple_modifie;

public class Rectangle {
    private float longueur;
    private float largeur;

    public Rectangle(float longueur, float largeur) {
        this.longueur = longueur;
        this.largeur = largeur;
    }

    public float calculerAire() {
        return longueur * largeur;
    }

    public float calculerPerimetre() {
        return 2 * (longueur + largeur);
    }
}