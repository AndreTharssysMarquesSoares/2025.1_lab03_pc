import java.util.concurrent.Semaphore;
import java.lang.Thread;

class Consumer extends Thread{
    private final Buffer buffer;
    private final int sleepTime;
    private final int id;
    private final Semaphore bufferCheio, bufferVazio, mutex;
    
    public Consumer(int id, Buffer buffer, int sleepTime, Semaphore bufferCheio, Semaphore bufferVazio, Semaphore mutex) {
        this.id = id;
        this.buffer = buffer;
        this.sleepTime = sleepTime;
        this.bufferCheio = bufferCheio;
        this.bufferVazio = bufferVazio;
        this.mutex = mutex;
    }
    
    @Override
    public void run() {
        try {
            while (true) {
                bufferVazio.acquire();
                mutex.acquire();
                int item = buffer.remove();
                if (item == -1) {
                    mutex.release();
                    break;
                }
                System.out.println("Consumer " + id + " consumed item " + item);
                Thread.sleep(sleepTime);
                mutex.release();
                bufferCheio.release();
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}