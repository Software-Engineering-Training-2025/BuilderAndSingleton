package org.example;


public class UserData {
    private  String firstName;
    private  String lastName;
    private  int age;
    private  String email;

    public UserData(UserDataBuilder userDataBuilder) {
        lastName = userDataBuilder.lastName;
        firstName = userDataBuilder.firstName;
        age = userDataBuilder.age;
        email = userDataBuilder.email;
    }
    public UserData(Builder builder) {
        lastName = builder.lastName;
        firstName = builder.firstName;
        age = builder.age;
        email = builder.email;
    }

    public String getFirstName() {
        return firstName;
    }
    public static class Builder {
        private String firstName;
        private String lastName;
        private int age;
        private String email;

        public Builder(String firstName, String lastName){
            this.firstName = firstName;
            this.lastName = lastName;
        }
//        public Builder firstName(String firstName) {
//            this.firstName = firstName;
//            return this;
//        }
//
//        public Builder lastName(String lastName) {
//            this.lastName = lastName;
//            return this;
//        }

        public Builder age(int age) {
            this.age = age;
            return this;
        }

        public Builder email(String email) {
            this.email = email;
            return this;
        }
        public UserData build(){
            return new UserData(this);
        }
    }
    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}
