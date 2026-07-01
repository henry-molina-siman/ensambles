package com.siman.ensambles.domain;

import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

/**
 * AGOTADO es CHAR(1) CHECK (AGOTADO IN ('S','N')) en BD, no el BOOLEAN/NUMBER(1)
 * que JPA mapea por defecto para boolean.
 */
@Converter
public class SiNoConverter implements AttributeConverter<Boolean, String> {

    @Override
    public String convertToDatabaseColumn(Boolean attribute) {
        if (attribute == null) {
            return null;
        }
        return attribute ? "S" : "N";
    }

    @Override
    public Boolean convertToEntityAttribute(String dbData) {
        if (dbData == null) {
            return null;
        }
        return "S".equals(dbData);
    }
}
