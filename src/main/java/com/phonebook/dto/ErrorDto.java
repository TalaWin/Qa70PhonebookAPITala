package com.phonebook.dto;

import lombok.Setter;
import lombok.Getter;
import lombok.ToString;
import lombok.Builder;

@Setter
@Getter
@ToString
@Builder

public class ErrorDto {

    private String timestamp;
    private int status;
    private String error;
    private Object message;
    private String path;

//{ взято из 
//  "timestamp": "2025-12-15T09:05:47.190Z",
//  "status": 0,
//  "error": "string",
//  "message": "string",
//  "path": "string"
//}

}
