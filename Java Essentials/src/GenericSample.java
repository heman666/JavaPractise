import java.util.List;

public class GenericSample {
    public static void main(String[] args) {
        GenericClassEx<Integer> intPrinter = new GenericClassEx<Integer>(20);
        intPrinter.print();

        GenericClassEx<String> strPrinter = new GenericClassEx<String>("Hemanth");
        strPrinter.print();

        GenericSample.shout("Holy fuck");

        // Wildcards are used when we don't know what type would be passed. Generally T is used but when you are dealing with
        // collections then ? needs to be used because Integer is a subclass of Object but List<Integer> isn't a subclass of List<Object>


    }



    public static <T> void shout(T thingToPrint){
        System.out.println(thingToPrint + "!!!!!!!!!");
    }


    public static <T,V> void shout2(T thingToPrint, V anotherThing){
        System.out.println(thingToPrint + "!!!!!!!!!");
        System.out.println(anotherThing + "!!!!!!!!!");
    }

    public static void shout3(List<?>myList){
        System.out.println(myList);
    }
}
