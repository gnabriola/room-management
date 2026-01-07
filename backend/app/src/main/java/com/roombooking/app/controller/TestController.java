package com.roombooking.app.controller;

import com.roombooking.app.model.Role;
import com.roombooking.app.model.User;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestController {

    @GetMapping(path="/test")
    @ResponseBody
    public ResponseEntity<String> test() {
        return ResponseEntity.ok("Dupsko");
    }
}
