package org.example;

import javax.xml.crypto.Data;
import java.util.List;

public class DatabaseConnection {
    private static DatabaseConnection databaseConnection;
    private DatabaseConnection() {
        // open a new connection
        System.out.println("trying to connect to mysql database");
        try {
            Thread.sleep(10000);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        System.out.println("Connected to the database");
    }

    public synchronized static DatabaseConnection getInstance() {
        if(databaseConnection == null) {
            databaseConnection = new DatabaseConnection();
        }
        return databaseConnection;
    }

    public List<Integer> getUserIds(){
        return List.of(1,2,3,4,5,6);
    }

}
