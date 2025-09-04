import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;

public class Main {
    public static void main(String[] args) {
        // Cria a fila compartilhada com uma capacidade máxima de 5 mensagens.
        // Usar uma capacidade pequena ajuda a visualizar o bloqueio do produtor.
        BlockingQueue<String> queue = new ArrayBlockingQueue<>(5);

        // Cria o produtor e o consumidor, compartilhando a mesma fila.
        Producer producer = new Producer(queue);
        Consumer consumer = new Consumer(queue);

        // Cria e inicia as threads.
        Thread producerThread = new Thread(producer);
        Thread consumerThread = new Thread(consumer);

        System.out.println("Iniciando produtor e consumidor...");
        producerThread.start();
        consumerThread.start();

        // Opcional: esperar as threads terminarem
        try {
            producerThread.join();
            consumerThread.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        System.out.println("Processo concluído.");
    }
}