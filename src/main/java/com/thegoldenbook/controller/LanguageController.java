package com.thegoldenbook.controller;

import com.thegoldenbook.dto.language.LanguageResponseDTO;
import com.thegoldenbook.service.LanguageService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class LanguageController {

    private final LanguageService languageService;

    public LanguageController(LanguageService languageService) {
        this.languageService = languageService;
    }

    @GetMapping("/paises/{id}")
    LanguageResponseDTO findById(@PathVariable Integer id) {
        return languageService.findById(id);
    }



}
