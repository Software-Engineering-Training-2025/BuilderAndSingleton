package org.example;

import java.util.List;

public class UtilyClass {
    public List<Integer> getAllIds() throws Exception {
        DatabaseConnection databaseConnection2 =  DatabaseConnection.getInstance();;
        List<Integer> userIds1 = databaseConnection2.getUserIds();
        System.out.println(userIds1.size());
        return userIds1;
    }
}
