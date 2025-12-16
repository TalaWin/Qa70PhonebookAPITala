package com.phonebook.tests.restassured;

import com.phonebook.dto.ContactDto;
import com.phonebook.dto.ErrorDto;
import io.restassured.http.ContentType;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.equalTo;

public class DeleteContactRATests extends TestBase {

    String id;

    @BeforeMethod
    public void precondition() {
        ContactDto contactDto = ContactDto.builder()
                .name("Tala")
                .lastName("QA")
                .email("Test@gmail.com")
                .phone("1234567890")
                .address("Berlin")
                .description("created for PUT test")
                .build();

        String message = given()
                .header(AUTHORIZATION, TOKEN)
                .body(contactDto)
                .contentType(ContentType.JSON)
                .when()
                .post("contacts")
                .then()
                .extract().path("message");
        //System.out.println(message);
        //Contact was added! ID: d6fb62b8-8350-4012-a956-ae20928a3660
        String[] split = message.split(": ");
        id = split[1];

    }

    @Test
    public void deleteContactSuccessTest() {
        //String message =
        given()
                .header(AUTHORIZATION, TOKEN)
                .when()
                .delete("contacts/" + id)
                .then()
                .assertThat().statusCode(200)
                //.extract().path("message");
                //System.out.println(message);
                //Contact was deleted!
                .assertThat().body("message", equalTo("Contact was deleted!"));

    }

    @Test
    public void DeleteContactByWrongId() {
        //ErrorDto errorDto =
        given()
                .header(AUTHORIZATION, TOKEN)
                .when()
                .delete("contacts/772b9480-921f-4786-9853-af926b49f99")
                .then()
                .assertThat().statusCode(400)
                // .extract().body().as(ErrorDto.class);
                //System.out.println(errorDto.getMessage());
                //Contact with id: 3b1a0024-922f-4cd7-9745-153e7a241788 not found in your contacts!
                .assertThat().body("message", containsString("not found in your contacts!"));
    }

}