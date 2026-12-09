package exemple_modifie;

public class ClientTrapeze {
    public static void main(String[] args) {
        Trapeze trapeze = new Trapeze(8f, 4f, 5f, 5.4f, 5.4f);
        Icarre trapezeAdapte = new AdaptTrapeze(trapeze);

        System.out.println("Trapeze adapte - Aire : " + trapezeAdapte.aire());
        System.out.println("Trapeze adapte - Perimetre : " + trapezeAdapte.perimetre());
    }
}