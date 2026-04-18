package com.example.queuingmechanism.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ApplicationFormRequest {
    private String name;
    private String email;
    private String phone;
    private String message;
}
