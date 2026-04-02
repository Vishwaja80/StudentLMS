package com.example.studentlms.controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

import java.util.Map;
@RestController
@RequestMapping("/ai")
@CrossOrigin(origins="http://localhost:3000")
public class AIController {
    @PostMapping("/ask")
public String ask(@RequestBody Map<String,String> request){

String question = request.get("question");

String api = "https://api-inference.huggingface.co/models/microsoft/DialoGPT-medium";

RestTemplate restTemplate = new RestTemplate();

return restTemplate.postForObject(api,question,String.class);

}
}
