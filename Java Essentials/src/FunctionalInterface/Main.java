package FunctionalInterface;

public class Main {

    public static void main(String[] args) {
        Interface1 int1 = new SubClass1();
        System.out.println(int1.toString());


        Interface2 int2 = new SubClass2();
        System.out.println(int2.toString());

        Interface1 int12 = new Interface1() {
            @Override
            public void timePass() {
                System.out.println("Anonymous class implementation");
            }
        };

        Interface1 int13 = () -> {
            System.out.println("Lambda Expression Implementation");
        };
    }
}
