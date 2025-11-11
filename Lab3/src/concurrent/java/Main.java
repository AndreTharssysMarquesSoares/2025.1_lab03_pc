import java.util.concurrent.Semaphore;

public class Main {
    public static void main(String[] args) {
        if (args.length != 5) {
            System.out.println("Use: java Main <num_producers> <max_items_per_producer> <producing_time> <num_consumers> <consuming_time>");
            return;
        }
        
        int numProducers = Integer.parseInt(args[0]);
        int maxItemsPerProducer = Integer.parseInt(args[1]);
        int producingTime = Integer.parseInt(args[2]);
        int numConsumers = Integer.parseInt(args[3]);
        int consumingTime = Integer.parseInt(args[4]);
        
        Buffer buffer = new Buffer();
        
        Semaphore bufferCheio = new Semaphore(100);
        Semaphore bufferVazio = new Semaphore(0);
        Semaphore mutex = new Semaphore(1);

        for (int i = 1; i <= numProducers; i++) {
            Producer producer = new Producer(i, buffer, maxItemsPerProducer, producingTime, bufferCheio, bufferVazio, mutex);
            System.out.print("Produtor " + i + " iniciou");
            producer.start();
        }
        
        for (int i = 1; i <= numConsumers; i++) {
            Consumer consumer = new Consumer(i, buffer, consumingTime, bufferCheio, bufferVazio, mutex);
            System.out.print("Consumidor " + i + " iniciou");
            consumer.start();
        }
    }
}
