package exemple_cours;

public class Client {
    public static void main(String[] args) {
        Icarre carre = new Carre(10f);
        System.out.println("Carre - Aire : " + carre.aire() + ", Perimetre : " + carre.perimetre());

        Rectangle rect = new Rectangle(12f, 2f);
        Icarre rectAdapte = new AdaptRectangle(rect);
        System.out.println("Rectangle adapte - Aire : " + rectAdapte.aire() + ", Perimetre : " + rectAdapte.perimetre());
    }
}