import java.util.List;

public class Main {
    public static void main(String[] args) {

            List<String> strings = List.of("I", "am", "a", "list", "of", "Strings");
//            System.out.println(strings.stream().count());
//
//            strings.forEach(System.out::println);

            InterfaceA a1 = () -> System.out.println("Called a functional interface");
            Main.printSample(() -> System.out.println("Called a functional interface"));
    }

    static void printSample(InterfaceA a){
        System.out.println("Hello World!!!!");
    }
}