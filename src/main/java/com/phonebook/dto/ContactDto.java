package com.phonebook.dto;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Setter
@Getter
@ToString
@Builder

public class ContactDto {
//    {    взято из https://contactapp-telran-backend.herokuapp.com/swagger-ui/index.html#/Contact%20Controller/getContacts
//        id	string
//        name*	string
//        lastName*	string
//        email	string
//        phone	string
//        pattern: ^\d{10,15}$
//        address*	string
//        description	string
//    }

    private String id;
    private String name;
    private String lastName;
    private String email;
    private String phone;
    private String address;
    private String description;



}


