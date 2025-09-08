package com.practice.basics;

public class HomePageTest {

    public static void main(String[] args) {
        System.out.println("Starting Home Page Test..."); 
        checkHomePage();
        
        System.out.println("Starting Login Page Test..."); 
        checkLoginPage();
    }

    public static void checkHomePage() {
        boolean homePageVisible = true;
        System.out.println(homePageVisible ? "Home page is visible." : "Home page failed to load.");
    }

    public static void checkLoginPage() {
        boolean loginPageVisible = true; 
        System.out.println(loginPageVisible ? "Login page is displayed." : "Login page failed to load.");
    }
}
