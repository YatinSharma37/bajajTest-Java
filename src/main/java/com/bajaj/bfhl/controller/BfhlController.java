package com.bajaj.bfhl.controller;

import com.bajaj.bfhl.dto.BfhlRequest;
import com.bajaj.bfhl.dto.BfhlResponse;
import com.bajaj.bfhl.service.BfhlService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
public class BfhlController {

    @Autowired
    private BfhlService bfhlService;

    private static final String OFFICIAL_EMAIL = "yatin1601.be23@chitkarauniversity.edu.in"; // Replace with actual
                                                                                             // email

    @PostMapping("/bfhl")
    public BfhlResponse handleBfhlRequest(@RequestBody BfhlRequest request) {
        Map<String, Object> data = new HashMap<>();

        if (request.getFibonacci() != null) {
            data.put("fibonacci", bfhlService.calculateFibonacci(request.getFibonacci()));
        }
        if (request.getPrime() != null) {
            data.put("prime", bfhlService.filterPrimes(request.getPrime()));
        }
        if (request.getLcm() != null) {
            data.put("lcm", bfhlService.calculateLcm(request.getLcm()));
        }
        if (request.getHcf() != null) {
            data.put("hcf", bfhlService.calculateHcf(request.getHcf()));
        }
        if (request.getAI() != null) {
            data.put("AI", bfhlService.getAiResponse(request.getAI()));
        }

        return new BfhlResponse(true, OFFICIAL_EMAIL, data);
    }

    @GetMapping("/health")
    public Map<String, Object> healthCheck() {
        Map<String, Object> response = new HashMap<>();
        response.put("is_success", true);
        response.put("official_email", OFFICIAL_EMAIL);
        return response;
    }
}
