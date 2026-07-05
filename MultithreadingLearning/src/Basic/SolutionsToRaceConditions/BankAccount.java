package Basic.SolutionsToRaceConditions;

class BankAccount {
    private int balance = 100;

    public void withdraw(int amount) {
        if (balance >= amount) {
            System.out.println(Thread.currentThread().getName() + " is withdrawing...");
            balance -= amount;
            System.out.println(Thread.currentThread().getName() + " finished. Balance: " + balance);
        } else {
            System.out.println("Insufficient funds for " + Thread.currentThread().getName());
        }
    }

    public synchronized void withdraw2(int amount) {
        // The whole method is now a "Critical Section"
        if (balance >= amount) {
            balance -= amount;
            System.out.println(Thread.currentThread().getName() + " finished. Balance: " + balance);
        }else {
            System.out.println("Insufficient funds for " + Thread.currentThread().getName());
        }
    }

    public static void main(String[] args) throws InterruptedException {
        BankAccount ba = new BankAccount();

//        Runnable task = () -> {
//            ba.withdraw(100);
//        };
//
//        Thread t1 = new Thread(task);
//        Thread t2 = new Thread(task);
//
//        t1.start();
//        t2.start();
//
//        t1.join();
//        t2.join();

        Runnable task2 = () -> {
            ba.withdraw2(100);
        };

        Thread t3 = new Thread(task2);
        Thread t4 = new Thread(task2);

        t4.start();
        t3.start();

        t3.join();
        t4.join();


        System.out.println("Ending thread: " + Thread.currentThread().getName());

    }

}
