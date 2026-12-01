package com.thegoldenbook.dto.language;

public record LanguageResponseDTO(
        Integer id,
        String name,
        String iso639,
        String locale
) {
}
