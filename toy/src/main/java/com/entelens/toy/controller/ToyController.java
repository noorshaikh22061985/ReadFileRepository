package com.entelens.toy.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.entelens.toy.model.Toy;
import com.entelens.toy.service.ToyFileService;

@RestController
public class ToyController {

    private final ToyFileService toyFileService;

    public ToyController(ToyFileService toyFileService) {
        this.toyFileService = toyFileService;
    }

    @GetMapping("/toys")
    public List<Toy> getToys() {
        return toyFileService.readToysFromFile();
    }
}
