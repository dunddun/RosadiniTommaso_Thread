/**
 * Classe padre che gestisce l'intero processo di produzione della ceramica.
 * Avvia i thread delle fasi e aspetta che finiscano tramite join().
 */
public class ProcessoPadre {

    /**
     * Metodo prncipale, crea e avvia i thread delle tre fasi
     * e attende il loro completamento.
     */
    public static void main(String[] args) {

        System.out.println("Inizio produzione vasellame in ceramica...");

        // Creo i thread delle fasi del processo
        FaseModellazione modellazione = new FaseModellazione();
        FaseEssiccazione essiccazione = new FaseEssiccazione();
        FaseCottura cottura = new FaseCottura();

        // Avvio i thread in parallelo
        modellazione.start();
        essiccazione.start();
        cottura.start();

        // Aspetto che tutti i thread finiscano il loro lavoro
        try {
            modellazione.join();
            cottura.join();
            essiccazione.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println("Produzione del vasellame terminata!");

    }
}