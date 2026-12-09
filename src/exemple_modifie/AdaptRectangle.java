
package exemple_modifie;

public class AdaptRectangle implements Icarre {
    private Rectangle rectangle;

    public AdaptRectangle(Rectangle rectangle) {
        this.rectangle = rectangle;
    }

    @Override
    public float aire() {
        return rectangle.calculerAire();
    }

    @Override
    public float perimetre() {
        return rectangle.calculerPerimetre();
    }
}
