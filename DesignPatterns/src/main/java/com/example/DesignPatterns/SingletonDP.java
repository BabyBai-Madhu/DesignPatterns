package com.example.DesignPatterns;

//single object through the application
//Adg---1)Used for design pattern, 2) keeps heap memory efficient
//eg : read config prop file(configuration management)- make singleton and use everywhere.

// public class, private static DM , private constructor and static get method
//single object but multiple ref's

public class SingletonDP {
    private static SingletonDP sp;
    private static int count;

    private SingletonDP() {
        count++;
    }

    static SingletonDP getInstance() {
        if (count == 0) {
            sp = new SingletonDP();
        }
        return sp;

    }

}

  class MainClass{
    public static void main(String[] args) {
        SingletonDP sp = SingletonDP.getInstance();
        SingletonDP sp1 = SingletonDP.getInstance();
    }
}
