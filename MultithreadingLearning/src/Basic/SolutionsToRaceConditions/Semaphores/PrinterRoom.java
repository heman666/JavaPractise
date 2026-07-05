package Basic.SolutionsToRaceConditions.Semaphores;

import java.util.concurrent.Semaphore;

class PrinterRoom {
    // We only have 3 printers (3 permits)
    private final Semaphore printerPool = new Semaphore(2);

    public void printDocument(String employeeName) {
        try {
            System.out.println(employeeName + " is waiting for a printer...");

            // 1. Try to get a permit
            printerPool.acquire();

            // 2. Critical Section (Only 3 threads can be here at once)
            System.out.println(employeeName + " starts printing!");
            Thread.sleep(2000); // Simulate printing time
            System.out.println(employeeName + " is done printing.");

        } catch (InterruptedException e) {
            e.printStackTrace();
        } finally {
            // 3. ALWAYS release the permit in a finally block
            printerPool.release();
        }
    }

    public static void main(String[] args) throws InterruptedException {
        PrinterRoom room = new PrinterRoom();
        Runnable emplaoyee1 = () -> {
          room.printDocument("Employee1");
        };

        Runnable emplaoyee2 = () -> {
            room.printDocument("Employee2");
        };

        Runnable emplaoyee3 = () -> {
            room.printDocument("Employee3");
        };

        Runnable emplaoyee4 = () -> {
            room.printDocument("Employee4");
        };

        Thread t1 = new Thread(emplaoyee1);
        Thread t2 = new Thread(emplaoyee2);
        Thread t3 = new Thread(emplaoyee3);
        Thread t4 = new Thread(emplaoyee4);

        t1.start();;
        t2.start();
        t3.start();
        t4.start();

        t1.join();
        t2.join();
        t3.join();
        t4.join();

        System.out.println("Program Exiting!");

    }


}