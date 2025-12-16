package com.phonebook.tests.restassured;

import io.restassured.RestAssured;
import org.testng.annotations.BeforeMethod;

public class TestBase {

    public static final String TOKEN = "eyJhbGciOiJIUzI1NiJ9.eyJyb2xlcyI6WyJST0xFX1VTRVIiXSwic3ViIjoibWl0eWNhbjM4QGdtYWlsLmNvbSIsImlzcyI6IlJlZ3VsYWl0IiwiZXhwIjoxNzY2Mzk5MzA0LCJpYXQiOjE3NjU3OTkzMDR9.TLR_uxzeqkjGhzFcIT5fT_OueHSwqrqQFp0EujBehqE";
    public static final String AUTHORIZATION = "Authorization";

    @BeforeMethod
    public void init(){
        RestAssured.baseURI = "https://contactapp-telran-backend.herokuapp.com/";
        RestAssured.basePath = "/v1";

    }
}
