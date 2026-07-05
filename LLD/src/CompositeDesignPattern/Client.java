package CompositeDesignPattern;

public class Client {
    public static void main(String[] args) {
        FileSystemComponent file1 = new FileComponent("file1.txt", 1);
        FileSystemComponent file2 = new FileComponent("file2.txt", 1);
        FolderComponent root = new FolderComponent("root", 1);

        root.add(file1);
        root.add(file2);

        FolderComponent folder1 = new FolderComponent("folder1", 1);

        FileSystemComponent file3 = new FileComponent("file3.txt", 1);
        FileSystemComponent file4 = new FileComponent("file4.txt", 1);
        FileSystemComponent file5 = new FileComponent("file5.txt", 1);

        folder1.add(file3);
        folder1.add(file4);
        folder1.add(file5);

        root.add(folder1);

        root.ls();
        root.openAll();

        FileSystemComponent cwd = root.cd("folder1");
        cwd.ls();

    }
}
