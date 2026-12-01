package com.thegoldenbook.mapper;

import com.thegoldenbook.dto.language.LanguageResponseDTO;
import com.thegoldenbook.entity.LanguageEntity;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface LanguageMapper {

    LanguageResponseDTO toDTO (LanguageEntity entity);

}
