public class GenericClassEx <T>{
    T thingToPrint;

    public GenericClassEx(T thingToPrint){
        this.thingToPrint = thingToPrint;
    }

    public void print(){
        System.out.println(this.thingToPrint);
    }
}
