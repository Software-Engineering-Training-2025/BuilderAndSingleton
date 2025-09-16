package org.example;

public class UserDataBuilder {
    public String firstName;
    public String lastName;
    public int age;
    public String email;

    public UserDataBuilder firstName(String firstName) {
        this.firstName = firstName;
        return this;
    }

    public UserDataBuilder lastName(String lastName) {
        this.lastName = lastName;
        return this;
    }

    public UserDataBuilder age(int age) {
        this.age = age;
        return this;
    }

    public UserDataBuilder email(String email) {
        this.email = email;
        return this;
    }
    public UserData build(){
        return new UserData(this);
    }
}
