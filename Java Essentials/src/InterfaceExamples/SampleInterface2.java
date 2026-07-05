package InterfaceExamples;

public interface SampleInterface2 {
    default void somemethod(){
        System.out.println("From Sample Interface 2");
    }
}
