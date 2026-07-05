package DocumentEditor.OptimizedVersion;

public class NextlineElement extends DocElement{

    public NextlineElement() {
        this.context = "\n";
    }

    @Override
    String render() {
        return this.context;
    }
}
