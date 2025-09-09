package com.example.spring_sample.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.spring_sample.service.TestService;

@RestController
public class TestController {
  
  private final TestService service;
  
  public TestController( TestService service ) {
    this.service = service;
  }
  
  @GetMapping( "/" )
  public void doGet() {
    service.writeData();
    return;
  }

}
