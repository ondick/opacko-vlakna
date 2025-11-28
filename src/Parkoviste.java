public class Parkoviste {
    private int pocetMist = 30;


    public synchronized void vjezd(int pocet){
        if (pocetMist >= pocet){
            pocetMist -= pocet;
            System.out.println("Vjelo "+ pocet+" aut, volných míst zbývá "+ pocetMist);

        }
        else{
            throw new IllegalArgumentException("vyjimka");
        }
    }
    public synchronized void vyjezd(int pocet){
        if ((pocetMist + pocet)>30){

            throw new MoreThan30("Je tam vic nez 30");
        }
        else{
            pocetMist += pocet;
            System.out.println("Vyjelo "+pocet+" aut, volých míst je nyní "+pocetMist);

        }
    }

    public int getPocetMist() {
        return pocetMist;
    }
}
