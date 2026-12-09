package exemple_modifie;

public class AdaptTrapeze implements Icarre {
    private Trapeze trapeze;

    public AdaptTrapeze(Trapeze trapeze) {
        this.trapeze = trapeze;
    }

    @Override
    public float aire() {
        return trapeze.aireTrapeze();
    }

    @Override
    public float perimetre() {
        return trapeze.perimetreTrapeze();
    }
}