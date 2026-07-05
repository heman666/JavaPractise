import java.util.concurrent.*;

public class RyanAndMonicaBankTest {
    public static void main(String[] args) {
        BankAccount account = new BankAccount();
        RyanAndMonicaJob ryan = new RyanAndMonicaJob("Ryan", account, 50);
        RyanAndMonicaJob monica = new RyanAndMonicaJob("Monica", account, 100);
        ExecutorService executor = Executors.newFixedThreadPool(2);
        executor.execute(ryan);
        executor.execute(monica);
        executor.shutdown();
    }
}

class RyanAndMonicaJob implements Runnable{
    private final String name;
    private final BankAccount account;
    private final int amountToSpend;

    RyanAndMonicaJob(String name, BankAccount account, int amountToSpend){
        this.name = name;
        this.account = account;
        this.amountToSpend = amountToSpend;
    }

    @Override
    public void run() {
        System.out.println("Current Running thread in run method:" + Thread.currentThread().getName());
        goShopping(amountToSpend);
        System.out.println("Current Running thread in run method:" + Thread.currentThread().getName());
    }

//    private void goShopping(int amountToSpend){
//        System.out.println("Current Running thread: entered getShopping: " + Thread.currentThread().getName());
//        if (account.getBalance() >= amountToSpend){
//            System.out.println("Current Running thread: Entered If statement" + Thread.currentThread().getName());
//            System.out.println(name + " is about to spend");
//            System.out.println("Current Running thread: Before Spending the amount" + Thread.currentThread().getName());
//            account.spend(amountToSpend);
//            System.out.println("Current Running thread: After Spending the Amount" + Thread.currentThread().getName());
//            System.out.println(name + " finishes spending");
//            System.out.println("Current Running thread: Ending If" + Thread.currentThread().getName());
//        }else{
//            System.out.println("Current Running thread: entering else" + Thread.currentThread().getName());
//            System.out.println("Sorry not enough for " + name);
//            System.out.println("Current Running thread: ending else" + Thread.currentThread().getName());
//        }
//    }

    private void goShopping(int amountToSpend){
        synchronized (account){
        System.out.println("Current Running thread: entered getShopping: " + Thread.currentThread().getName());
        if (account.getBalance() >= amountToSpend){
            System.out.println("Current Running thread: Entered If statement" + Thread.currentThread().getName());
            System.out.println(name + " is about to spend");
            System.out.println("Current Running thread: Before Spending the amount" + Thread.currentThread().getName());
            account.spend(amountToSpend);
            System.out.println("Current Running thread: After Spending the Amount" + Thread.currentThread().getName());
            System.out.println(name + " finishes spending");
            System.out.println("Current Running thread: Ending If" + Thread.currentThread().getName());
        }else{
            System.out.println("Current Running thread: entering else" + Thread.currentThread().getName());
            System.out.println("Sorry not enough for " + name);
            System.out.println("Current Running thread: ending else" + Thread.currentThread().getName());
        }
    }
    }



//    private void goShopping(int amountToSpend){
//       synchronized (account) {
//           if (account.getBalance() >= amountToSpend) {
//               System.out.println(name + " is about to spend");
//               account.spend(amountToSpend);
//               System.out.println(name + " finishes spending");
//           } else {
//               System.out.println("Sorry not enough for " + name);
//           }
//       }
//    }

}

class BankAccount {
    private int balance = 100;
    public int getBalance() {
        System.out.println("Current Running thread: got into getBalance method" + Thread.currentThread().getName());
        return balance;
    }
    public void spend(int amount) {
        System.out.println("Current Running thread: Beginning Spend" + Thread.currentThread().getName());
        balance = balance - amount;
        System.out.println(Integer.toString(balance) + " from " + Thread.currentThread().getName());
        System.out.println("Current Running thread: Subtracted balance" + Thread.currentThread().getName());
        if (balance < 0) {
            System.out.println("Current Running thread: inside if inside balance comparison" + Thread.currentThread().getName());
            System.out.println("Overdrawn!");
            System.out.println("Current Running thread: exiting if inside balance comparison" + Thread.currentThread().getName());
        }
    }
}