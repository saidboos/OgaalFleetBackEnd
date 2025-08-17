package com.example.demo.response;


import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class CommonRes {
    private int code;
    private String msg;
}
