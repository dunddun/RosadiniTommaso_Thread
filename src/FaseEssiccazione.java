/**
 * Thread che simula la fase di essiccazione dell'argilla.
 * Usa uno sleep() per rappresentare il tempo necessario.
 */
public class FaseEssiccazione extends Thread {

    @Override

    //Simula l'inizio e la fine dell'essiccazione
    public void run() {

        System.out.println("Inizio l'essiccazione del vasellame...");

        try {
            sleep(600); // tempo che serve per l'Essiccazione
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println("Finisco l'essiccazione del vasellame.");
    }
}
