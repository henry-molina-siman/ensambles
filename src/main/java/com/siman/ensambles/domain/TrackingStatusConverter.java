package com.siman.ensambles.domain;

import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

import java.util.Locale;

/**
 * CK_SOLICITUD_TRACKING en Oracle compara contra valores lowercase
 * ('creada', 'despachada'...). @Enumerated(STRING) persistiría enum.name()
 * tal cual ("CREADA"), violando ese CHECK - de ahí este converter dedicado.
 */
@Converter(autoApply = true)
public class TrackingStatusConverter implements AttributeConverter<TrackingStatus, String> {

    @Override
    public String convertToDatabaseColumn(TrackingStatus attribute) {
        return attribute == null ? null : attribute.name().toLowerCase(Locale.ROOT);
    }

    @Override
    public TrackingStatus convertToEntityAttribute(String dbData) {
        return dbData == null ? null : TrackingStatus.valueOf(dbData.toUpperCase(Locale.ROOT));
    }
}
