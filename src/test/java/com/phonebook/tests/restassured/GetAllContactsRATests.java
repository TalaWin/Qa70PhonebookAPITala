package com.phonebook.tests.restassured;

import com.phonebook.dto.AllContactsDto;
import com.phonebook.dto.ContactDto;
import org.testng.annotations.Test;

import java.net.http.HttpResponse;

import static io.restassured.RestAssured.given;


public class GetAllContactsRATests extends TestBase {

    @Test
    public void getAllContactsSuccessTests() {
        AllContactsDto contactsDto = given()
                .header(AUTHORIZATION, TOKEN)
                .when()
                .get("contacts")
                .then()
                .assertThat().statusCode(200)
                .extract().body().as(AllContactsDto.class);

        for (ContactDto contact: contactsDto.getContacts()){
            System.out.println(contact.getId()+"***" + contact.getName());
            System.out.println("*********************************************");
        }


    }
}
// Для примеров IDi-шники
//772b9480-921f-4786-9853-af926b49f99e***Alex
//*********************************************
//c3ef2381-5a09-4cd7-8a6d-dc82b330f191***Petr
//*********************************************
//5880dc6e-472c-4339-98d6-1f78b0169071***Ivan
//*********************************************
