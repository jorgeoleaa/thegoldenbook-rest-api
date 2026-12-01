package com.thegoldenbook.service;

import com.thegoldenbook.dto.language.LanguageResponseDTO;
import com.thegoldenbook.exception.ResourceNotFoundException;
import com.thegoldenbook.mapper.LanguageMapper;
import com.thegoldenbook.repository.LanguageRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class LanguageService {

    private final LanguageRepository languageRepository;
    private final LanguageMapper languageMapper;

    public LanguageService(LanguageRepository languageRepository, LanguageMapper languageMapper) {
        this.languageRepository = languageRepository;
        this.languageMapper = languageMapper;
    }

    @Transactional(readOnly = true)
    public LanguageResponseDTO findById(Integer id) {
        return languageRepository.findById(id)
                .map(languageMapper::toDTO)
                .orElseThrow(() -> new ResourceNotFoundException("Language", id));
    }
}
