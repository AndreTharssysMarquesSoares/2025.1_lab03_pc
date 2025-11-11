import java.lang.Thread;
import java.util.concurrent.Semaphore;
public class Producer extends Thread{
    private final Buffer buffer;
    private final int maxItems;
    private final int sleepTime;
    private final int id;
    private final Semaphore bufferCheio, bufferVazio, mutex;
    
    public Producer(int id, Buffer buffer, int maxItems, int sleepTime, Semaphore bufferCheio, Semaphore bufferVazio, Semaphore mutex) {
        this.id = id;
        this.buffer = buffer;
        this.maxItems = maxItems;
        this.sleepTime = sleepTime;
        this.bufferCheio = bufferCheio;
        this.bufferVazio = bufferVazio;
        this.mutex = mutex;
    }
    
    @Override
    public void run() {
        try {
                for (int i = 0; i < maxItems; i++) {
                    bufferCheio.acquire();
                    System.out.println("Producer " + id + "Buffer nao cheio ");
                    mutex.acquire();

                    Thread.sleep(sleepTime);
                    int item = (int) (Math.random() * 100);
                    System.out.println("Producer " + id + " produced item " + item);
                    buffer.put(item);

                    mutex.release();
                    bufferVazio.release();
                }  
                buffer.put(-1);
                System.out.println("Producer " + id + "finalizei");
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
