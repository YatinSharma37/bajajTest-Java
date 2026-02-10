package com.bajaj.bfhl.dto;

import lombok.Data;
import java.util.List;

@Data
public class BfhlRequest {
    private Integer fibonacci;
    private List<Integer> prime;
    private List<Integer> lcm;
    private List<Integer> hcf;
    @com.fasterxml.jackson.annotation.JsonProperty("AI")
    private String AI; // Matching the plan casing
}
