public class LambdaFunctions {
    // In traditional way to implement any interface we need to implement that on a class then ovveride the method and
    // then create an object of that class and then finally use the implementation.
    // To overcome this, we can use the lambda functions.
    // Point to note: The lambda functions are only applicable on functional interfaces, i.e interface that have only one method.
    // Here we are passing the implementation of an interface method without all the hardwork of doing the above steps.

    public static void main(String[] args) {
        Printable variable = () -> System.out.println("Printing the variable");
        printValues(variable);
    }



    static void printValues(Printable pb){
        pb.printData();
    }
}
