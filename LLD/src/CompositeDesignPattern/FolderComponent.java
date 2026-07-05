package CompositeDesignPattern;

import java.io.File;
import java.util.ArrayList;

public class FolderComponent implements FileSystemComponent {
    private String name;
    private int size;
    private ArrayList<FileSystemComponent> list;

    public FolderComponent(String name, int size) {
        this.name = name;
        this.size = size;
        list = new ArrayList<>();
    }

    public void add(FileSystemComponent item){
        list.add(item);
    }

    @Override
    public void ls() {
        for(FileSystemComponent component: list){
            System.out.println(component.getName());
        }
    }

    @Override
    public void openAll() {
        System.out.println(this.getName());
        for(FileSystemComponent component: list){
            component.openAll();
        }
    }

    @Override
    public int getSize() {
       int sizeToReturn = 0;
       for(FileSystemComponent component: list){
           sizeToReturn += component.getSize();
       }

       return sizeToReturn;
    }

    @Override
    public FileSystemComponent cd(String name) {
        FileSystemComponent nwd = null;
        for(FileSystemComponent component:list){
            if(name.equalsIgnoreCase(component.getName()) && component.isFolder()){
                nwd = component;
                break;
            }
        }
        return nwd;
    }

    @Override
    public String getName() {
        return this.name;
    }

    @Override
    public Boolean isFolder() {
        return true;
    }
}
