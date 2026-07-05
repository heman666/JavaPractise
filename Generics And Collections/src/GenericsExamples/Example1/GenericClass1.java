package GenericsExamples.Example1;

public class GenericClass1<T> {
    private T value;

    public void setValue(T value){
        this.value = value;
    }

    public T getValue(){
        return this.value;
    }
}
