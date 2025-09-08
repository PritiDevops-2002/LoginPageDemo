package com.practice.basics;

public class HomePageTest {
	
	

	    public static void main(String[] args) {
	        checkHomePage();
	    }

	    public static void checkHomePage() {
	        boolean homePageVisible = true;
	        System.out.println(homePageVisible ? "Home page is visible." : "Home page failed to load.");
	    }
	}
