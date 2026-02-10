package com.bajaj.bfhl.dto;

import lombok.Data;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class BfhlResponse {
    private Boolean is_success;
    private String official_email;
    private Object data;
}
