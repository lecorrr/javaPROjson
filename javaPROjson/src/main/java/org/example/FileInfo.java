package org.example;

public class FileInfo {

    private String name;
    private int size;
    private String type;

    public FileInfo(String name, int size, String type) {
        this.name = name;
        this.size = size;
        this.type = type;
    }

    public void setName(String name) { this.name = name; }
    public void setSize(int size) { this.size = size; }
    public void setType(String type) { this.type = type; }

    public String getName() { return name; }
    public int getSize() { return size; }
    public String getType() { return type; }



    @Override
    public String toString() {
        return "FileInfo{" +
                "name='" + name + '\'' +
                ", size=" + size +
                ", type='" + type + '\'' +
                '}';
    }
}
