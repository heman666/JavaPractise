package Reflection.Ex1;

public class Main {
    public static void main(String[] args) throws ClassNotFoundException {
        SampleClass sC1 = new SampleClass();
        Class sampleClass = Class.forName("Reflection.Ex1.SampleClass");
        System.out.println(sampleClass);
    }
}
