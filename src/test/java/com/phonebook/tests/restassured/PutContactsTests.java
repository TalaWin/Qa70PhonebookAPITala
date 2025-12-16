package com.phonebook.tests.restassured;

import com.phonebook.dto.ContactDto;
import io.restassured.http.ContentType;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.containsString;

public class PutContactsTests extends TestBase {

    String id;

    @BeforeMethod
    public void precondition() {

        ContactDto contactDto = ContactDto.builder()
                .name("Tala")
                .lastName("QA")
                .email("TestPut@gmail.com")
                .phone("12345678901")
                .address("Berlin")
                .description("created for PUT Test")
                .build();

        String message = given()
                .header(AUTHORIZATION, TOKEN)
                .body(contactDto)
                .contentType(ContentType.JSON)
                .when()
                .post("contacts")
                .then()
                .extract().path("message");

        String[] split = message.split(": ");
        id = split[1];
    }

    @Test
    public void putContactSuccessTest() {

        ContactDto contactToUpdate = ContactDto.builder()
                .id(id)
                .name("Tala")
                .lastName("QA_UPDATED")
                .email("updated@gmail.com")
                .phone("12345678902")
                .address("Kassel")
                .description("updated by PUT test")
                .build();

        given()
                .header(AUTHORIZATION, TOKEN)
                .body(contactToUpdate)
                .contentType(ContentType.JSON)
                .when()
                .put("contacts")
                .then()
                .assertThat().statusCode(200)
                .assertThat().body("message", containsString("updated"));
    }

    @Test
    public void putContactWrongPhoneTest() {

        ContactDto contactToUpdate = ContactDto.builder()
                .id(id)
                .name("Tala")
                .lastName("QA")
                .email("updatedTest@gmail.com")
                .phone("123456789QA")
                .address("Kassel")
                .description("updated by PUT test")
                .build();

        given()
                .header(AUTHORIZATION, TOKEN)
                .body(contactToUpdate)
                .contentType(ContentType.JSON)
                .when()
                .put("contacts")
                .then()
                .assertThat().statusCode(400);

    }


    @Test
    public void putContactUnauthorizedTest() {

        ContactDto contactToUpdate = ContactDto.builder()
                .id(id)
                .name("Tala")
                .lastName("QA")
                .email("testUnauthorized@gmail.com")
                .phone("12345678903")
                .address("Berlin")
                .description("no token")
                .build();

        given()
                // .header(AUTHORIZATION, TOKEN)
                .body(contactToUpdate)
                .contentType(ContentType.JSON)
                .when()
                .put("contacts")
                .then()
                .assertThat().statusCode(403);
    }

    @Test
    public void putContactNotFoundTest() {

        ContactDto contactToUpdate = ContactDto.builder()
                .id("772b9480-921f-4786-9853-af926b49f999")
                .name("Tala")
                .lastName("QA")
                .email("testNotFound@gmail.com")
                .phone("12345678904")
                .address("Berlin")
                .description("not found")
                .build();

        given()
                .header(AUTHORIZATION, TOKEN)
                .body(contactToUpdate)
                .contentType(ContentType.JSON)
                .when()
                .put("contacts")
                .then()
                .assertThat().statusCode(400)
                .assertThat().body("message", containsString("not found"));
    }
}
