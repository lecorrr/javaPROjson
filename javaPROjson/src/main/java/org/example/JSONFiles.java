package org.example;

import java.util.ArrayList;

public class JSONFiles {

        private int count;
        private ArrayList<FileInfo> files = new ArrayList<FileInfo>();

        public void addFile(FileInfo... files){
            for (FileInfo file: files) {
                this.files.add(file);
            }
        }

        private void fileUpdate(){
            this.count = this.files.size();
        }

        @Override
        public String toString() {
            this.fileUpdate();
            return "Files{" +
                    "count=" + count +
                    ", files=" + files +
                    '}';
        }
    }


