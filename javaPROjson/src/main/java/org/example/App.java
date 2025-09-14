package org.example;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;



public class App
{

    public static void main( String[] args )
    {

        try {
            Path filePath = Paths.get("data.json");

            if (!Files.exists(filePath)) {
                System.out.println("File not found: " + filePath.toAbsolutePath());
                return;
            }

            String content = Files.readString(filePath);
            JSONArray jsonArray = new JSONArray(content);
            JSONFiles jsonFiles = new JSONFiles();


            for (int i = 0; i < jsonArray.length(); i++) {
                JSONObject obj = jsonArray.getJSONObject(i);

                String name = obj.getString("name");
                int size = obj.getInt("size");
                String type = obj.getString("type");

                FileInfo fileInfo = new FileInfo(name, size, type);
                jsonFiles.addFile(fileInfo);
            }

            System.out.println(jsonFiles);

        } catch (IOException e) {
            e.printStackTrace();
        }

    }
}

