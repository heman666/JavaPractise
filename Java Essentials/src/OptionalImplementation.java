import java.util.Optional;

public class OptionalImplementation {
    public static void main(String[] args) {
        Optional<Cat> test = fetchCatbyName("temp");

        if(test.isPresent()){
            System.out.println(test.get().getAge());
        }else{
            System.out.println("Couldn't retrieve the name");
        }

        System.out.println(OptionalImplementation.class);

    }

//    public static Cat fetchCatbyName(String name){
//        Cat temp = new Cat(name, 5);
//
////        return temp;
//          return null;
//    }

    public static Optional<Cat> fetchCatbyName(String name){
        Cat temp = new Cat(name, 5);

//        return temp;
        return Optional.ofNullable(temp);
    }
}
