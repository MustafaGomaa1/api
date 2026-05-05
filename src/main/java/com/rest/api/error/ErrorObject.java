package com.rest.api.error;

import java.util.Date;

import lombok.Data;

@Data
public class ErrorObject {
    private Integer statisCode;
    private String message;
    private Date timeStamp;
}
