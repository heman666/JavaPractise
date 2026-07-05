package InterfaceExamples;

public class DefaultImplementation implements SampleInterface1, SampleInterface2{
    @Override
    public void somemethod(){
        System.out.println("Error gone because I implemented the method by overriding both the interface's default method");
    }
}
