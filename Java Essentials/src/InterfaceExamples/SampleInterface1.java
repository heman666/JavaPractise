package InterfaceExamples;

public interface SampleInterface1 {
    default void somemethod(){
        System.out.println("From Sample Interface 1");
    }
}
