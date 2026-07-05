package GenericsExamples.Example1;

public class Random3 extends Random1 implements Random2{
    @Override
    public void method1(){
        System.out.println("From Random3");
    }

    public static void main(String[] args) {
        Random3 rand3 = new Random3();
        rand3.method1();
    }
}
