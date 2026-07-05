package DocumentEditor.OptimizedVersion;

public class ImgElement extends DocElement{

    public ImgElement(String text) {
        this.context = "[Image Render -> " + text + "]";
    }

    @Override
    String render() {
        return this.context;
    }
}
