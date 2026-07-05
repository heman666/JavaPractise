import java.util.concurrent.*;

public class RyanAndMonicaBankTests2 {
    public static void main(String[] args) {
        BankAccount2 account = new BankAccount2();
        RyanAndMonicaJob2 ryan = new RyanAndMonicaJob2("Ryan", account, 50);
        RyanAndMonicaJob2 monica = new RyanAndMonicaJob2("Monica", account, 100);
        ExecutorService executor = Executors.newFixedThreadPool(2);
        executor.execute(ryan);
        executor.execute(monica);
        executor.shutdown();
    }
}

class RyanAndMonicaJob2 implements Runnable{
    private final String name;
    private final BankAccount2 account;
    private final int amountToSpend;

    RyanAndMonicaJob2(String name, BankAccount2 account, int amountToSpend){
        this.name = name;
        this.account = account;
        this.amountToSpend = amountToSpend;
    }

    @Override
    public void run() {
        goShopping(amountToSpend);
    }

    private void goShopping(int amountToSpend){
        if (account.getBalance() >= amountToSpend){
            System.out.println(name + " is about to spend");
            account.spend(amountToSpend);
            System.out.println(name + " finishes spending");
        }else{
            System.out.println("Sorry not enough for " + name);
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

class BankAccount2 {
    private int balance = 100;
    public int getBalance() {
        return balance;
    }
    public void spend(int amount) {
        balance = balance - amount;
        if (balance < 0) {
            System.out.println("Overdrawn!");
        }
    }
}