package com.bajaj.bfhl.service;

import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class BfhlService {

    public List<Integer> calculateFibonacci(int n) {
        List<Integer> fib = new ArrayList<>();
        if (n <= 0)
            return fib;
        if (n >= 1)
            fib.add(0);
        if (n >= 2)
            fib.add(1);
        for (int i = 2; i < n; i++) {
            fib.add(fib.get(i - 1) + fib.get(i - 2));
        }
        return fib;
    }

    public List<Integer> filterPrimes(List<Integer> numbers) {
        if (numbers == null)
            return new ArrayList<>();
        return numbers.stream().filter(this::isPrime).collect(Collectors.toList());
    }

    private boolean isPrime(int num) {
        if (num <= 1)
            return false;
        for (int i = 2; i <= Math.sqrt(num); i++) {
            if (num % i == 0)
                return false;
        }
        return true;
    }

    public int calculateLcm(List<Integer> numbers) {
        if (numbers == null || numbers.isEmpty())
            return 0;
        int result = numbers.get(0);
        for (int i = 1; i < numbers.size(); i++) {
            result = lcm(result, numbers.get(i));
        }
        return result;
    }

    private int lcm(int a, int b) {
        if (a == 0 || b == 0)
            return 0;
        return Math.abs(a * b) / hcf(a, b);
    }

    public int calculateHcf(List<Integer> numbers) {
        if (numbers == null || numbers.isEmpty())
            return 0;
        int result = numbers.get(0);
        for (int i = 1; i < numbers.size(); i++) {
            result = hcf(result, numbers.get(i));
        }
        return result;
    }

    private int hcf(int a, int b) {
        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }

    @org.springframework.beans.factory.annotation.Value("${gemini.api.key}")
    private String apiKey;

    @org.springframework.beans.factory.annotation.Value("${gemini.url}")
    private String apiUrl;

    public String getAiResponse(String prompt) {
        if (prompt == null || prompt.trim().isEmpty())
            return "No prompt provided";

        if (apiKey == null || apiKey.isEmpty()
                || apiKey.startsWith("AIzaSyAObymMTGUxqJw5XsMc76u4H5E0cCupt3w") == false) {
            // Fallback if key is somehow missing or default (though we are setting it now)
            // But actually, we will just use the injected value.
        }

        try {
            String url = apiUrl + apiKey;

            // Simple JSON construction
            String requestBody = "{ \"contents\": [{ \"parts\": [{ \"text\": \"" + escapeJson(prompt) + "\" }] }] }";

            org.springframework.web.client.RestTemplate restTemplate = new org.springframework.web.client.RestTemplate();
            org.springframework.http.HttpHeaders headers = new org.springframework.http.HttpHeaders();
            headers.setContentType(org.springframework.http.MediaType.APPLICATION_JSON);

            org.springframework.http.HttpEntity<String> entity = new org.springframework.http.HttpEntity<>(requestBody,
                    headers);

            String response = restTemplate.postForObject(url, entity, String.class);
            return response;

        } catch (Exception e) {
            return "Error calling AI: " + e.getMessage();
        }
    }

    private String escapeJson(String input) {
        if (input == null)
            return "";
        return input.replace("\"", "\\\"").replace("\n", " ");
    }
}
