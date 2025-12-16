package com.phonebook.dto;

import lombok.Setter;
import lombok.Getter;
import lombok.ToString;
import lombok.Builder;

@Setter
@Getter
@ToString
@Builder

public class AuthRequestDto {

    private String username;
    private String password;
}
