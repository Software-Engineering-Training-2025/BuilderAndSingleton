package org.example;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        DatabaseConnection databaseConnection = DatabaseConnection.getInstance();
        List<Integer> userIds = databaseConnection.getUserIds();
        System.out.println(userIds.size());
        DatabaseConnection databaseConnection2 = DatabaseConnection.getInstance();
        List<Integer> userIds1 = databaseConnection2.getUserIds();
        System.out.println(userIds1.size());

        UserData userData = new UserData.Builder("first", "last")
                    .email("123")
                    .build();


    }

}