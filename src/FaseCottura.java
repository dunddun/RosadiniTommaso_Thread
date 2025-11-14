/**
 * Thread che simula la fase di cottura dell'argilla.
 * Usa uno sleep() per rappresentare il tempo necessario.
 */
public class FaseCottura extends Thread {

    @Override

    //Simula l'inizio e la fine della cottura
    public void run() {

        System.out.println("Inizio la cottura nel forno...");

        try {
                sleep(900); // tempo che serve per la cottura
        } catch (InterruptedException e) {
                e.printStackTrace();
        }

        System.out.println("Finisco la cottura nel forno.");
    }
}
