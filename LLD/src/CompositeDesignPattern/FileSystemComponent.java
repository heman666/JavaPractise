package CompositeDesignPattern;

public interface FileSystemComponent {
    public void ls();
    public void openAll();
    public int getSize();
    public FileSystemComponent cd(String name);
    public String getName();
    public Boolean isFolder();
}
