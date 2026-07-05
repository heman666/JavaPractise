package DocumentEditor.OptimizedVersion;

public class TextElement extends DocElement{
    public TextElement(String text) {
        this.context = text;
    }

    @Override
    String render() {
        return this.context;
    }
}
