package CompositeDesignPattern;

public class FileComponent implements FileSystemComponent {
    private String name;
    private int size;

    public FileComponent(String name, int size) {
        this.name = name;
        this.size = size;
    }

    @Override
    public void ls() {
        System.out.println("File name: " + this.name);
    }

    @Override
    public void openAll() {
        System.out.println("File name: " + this.name);
    }

    @Override
    public int getSize() {
        return this.size;
    }

    @Override
    public FileSystemComponent cd(String name) {
        return null;
    }

    @Override
    public String getName() {
        return this.name;
    }

    @Override
    public Boolean isFolder() {
        return false;
    }
}
