package com.thegoldenbook.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import com.thegoldenbook.dto.language.LanguageResponseDTO;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

@SpringBootTest
public class LanguageServiceTest {

    @Autowired
    private LanguageService languageService;

    @Test
    void testFindById() {

        Integer languageId = 1;
        LanguageResponseDTO languageResponseDTO = languageService.findById(languageId);

        Assertions.assertNotNull(languageResponseDTO);

    }
}
