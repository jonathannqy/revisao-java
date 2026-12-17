package poo.interfaces;

import java.sql.DatabaseMetaData;

public class DataLoaderMain {
    public static void main(String[] args) {
        DataBaseLoader database = new DataBaseLoader();
        FileLoader fileloader = new FileLoader();
        
        database.load();
        database.remove();

        fileloader.load();
        fileloader.remove();

        database.CheckPermission();
        fileloader.CheckPermission();
    }
}
