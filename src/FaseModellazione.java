/**
 * Thread che simula la fase di modellazione dell'argilla.
 * Usa uno sleep() per rappresentare il tempo necessario.
 */
public class FaseModellazione extends Thread {

    @Override

    //Simula l'inizio e la fine della modellazione
    public void run() {

        System.out.println("Inizio la modellazione dell'argilla...");

        try {
            sleep(700); // tempo che serve per la modellazione
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println("Finisco la modellazione dell'argilla.");

    }
}
