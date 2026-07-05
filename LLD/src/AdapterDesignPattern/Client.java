package AdapterDesignPattern;

public class Client {
    public static void main(String[] args) {
        IThirdParty xmlProvider = new XMLProvider();
        IAdapter adapter = new JSONAdapter(xmlProvider);
        adapter.getJSON();
    }
}
