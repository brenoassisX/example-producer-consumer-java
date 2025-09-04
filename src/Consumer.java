import java.util.concurrent.BlockingQueue;

public class Consumer implements Runnable {
    private final BlockingQueue<String> queue;

    public Consumer(BlockingQueue<String> queue) {
        this.queue = queue;
    }

    @Override
    public void run() {
        try {
            String message;
            // O loop continua até que a mensagem "FIM" seja consumida.
            while (!(message = queue.take()).equals("FIM")) { // Retira da fila. Bloqueia se a fila estiver vazia.
                System.out.println("Consumindo: " + message);
                Thread.sleep(2000); // Simula um tempo para processar/consumir o item.
            }
            System.out.println("Consumidor finalizado.");
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}