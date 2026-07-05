package Basic.SolutionsToRaceConditions.ConditionalVariable;

import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

class SharedBuffer {
    private final ReentrantLock lock = new ReentrantLock();
    // Two separate "Intercoms" for the same door
    private final Condition bufferNotFull = lock.newCondition();
    private final Condition bufferNotEmpty = lock.newCondition();

    private final int[] buffer = new int[5];
    private int count = 0, putPtr = 0, takePtr = 0;

    public void produce(int item) throws InterruptedException {
        lock.lock();
        try {
            while (count == buffer.length) {
                // Buffer is full! Producers, wait in your specific room.
                bufferNotFull.await();
            }
            buffer[putPtr] = item;
            putPtr = (putPtr + 1) % buffer.length;
            count++;

            // Signal only the CONSUMERS that there is data
            bufferNotEmpty.signal();
        } finally {
            lock.unlock();
        }
    }

    public int consume() throws InterruptedException {
        lock.lock();
        try {
            while (count == 0) {
                // Buffer is empty! Consumers, wait in your specific room.
                bufferNotEmpty.await();
            }
            int item = buffer[takePtr];
            takePtr = (takePtr + 1) % buffer.length;
            count--;

            // Signal only the PRODUCERS that there is space
            bufferNotFull.signal();
            return item;
        } finally {
            lock.unlock();
        }
    }
}
