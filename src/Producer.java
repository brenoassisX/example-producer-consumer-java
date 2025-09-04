import java.util.concurrent.BlockingQueue;

public class Producer implements Runnable {
    private final BlockingQueue<String> queue;

    public Producer(BlockingQueue<String> queue) {
        this.queue = queue;
    }

    @Override
    public void run() {
        try {
            for (int i = 1; i <= 10; i++) {
                String message = "Mensagem " + i;
                System.out.println("Produzindo: " + message);
                queue.put(message); // Adiciona na fila. Bloqueia se a fila estiver cheia.
                Thread.sleep(1000); // Simula um tempo para produzir o item.
            }
            // Adiciona uma mensagem final para indicar que a produção terminou.
            queue.put("FIM");
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}