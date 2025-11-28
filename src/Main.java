import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        Parkoviste parkoviste = new Parkoviste();
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();
        Thread odebrat = new Thread(() -> {
            int pocet = rand.nextInt(1,6);
            parkoviste.vjezd(pocet);
            try {

                Thread.sleep(1000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        });

        Thread pridat = new Thread(() -> {
            int pocet = rand.nextInt(1,6);
            parkoviste.vyjezd(pocet);

            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        });

        Thread treti = new Thread(() -> {
            try {
                Thread.sleep(3000);
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
            System.out.println("kolik aut má vjet na parkoviště");
            int cislo1= sc.nextInt();
            System.out.println("kolik aut má vyjet z parkoviště");
            int cislo2= sc.nextInt();
            parkoviste.vjezd(cislo1);
            parkoviste.vyjezd(cislo2);
        });

        odebrat.start();
        odebrat.setUncaughtExceptionHandler((t, e) ->
                System.out.println("Kriticka chyba ve vlakne " + t.getName() + " error: " + e.getMessage())
        );
        pridat.start();
        pridat.setUncaughtExceptionHandler((t, e) ->
                System.out.println("Kriticka chyba ve vlakne " + t.getName() + " error: " + e.getMessage())
        );
        treti.start();
        treti.setUncaughtExceptionHandler((t, e) ->
                System.out.println("Kriticka chyba ve vlakne " + t.getName() + " error: " + e.getMessage())
        );

        odebrat.join();
        pridat.join();
        treti.join();

        System.out.println("Je tam mist: "+parkoviste.getPocetMist());



    }
}