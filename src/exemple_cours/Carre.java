package exemple_cours;

public class Carre implements Icarre {
    private float cote;

    public Carre(float cote) {
        this.cote = cote;
    }

    @Override
    public float aire() {
        return cote * cote;
    }

    @Override
    public float perimetre() {
        return 4 * cote;
    }
}