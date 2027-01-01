package com.opspilot.modules.identity.models;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.UUID;

import org.junit.jupiter.api.Test;

import com.opspilot.core.BusinessException;
import com.opspilot.core.ErrorCodeEnum;

class OrganizationIdTest {
    @Test
    void parsesValidStringAndComparesByValue() {
        UUID uuid = UUID.randomUUID();

        assertEquals(OrganizationId.of(uuid), OrganizationId.of(uuid.toString()));
    }

    @Test
    void rejectsMalformedStringAsBadRequest() {
        var ex = assertThrows(BusinessException.class, () -> OrganizationId.of("not-a-uuid"));

        assertEquals(ErrorCodeEnum.BAD_REQUEST, ex.getErrorCode());
        assertEquals("Organization ID is invalid", ex.getMessage());
    }

    @Test
    void rejectsBlankStringAsBadRequest() {
        var ex = assertThrows(BusinessException.class, () -> OrganizationId.of(" "));

        assertEquals(ErrorCodeEnum.BAD_REQUEST, ex.getErrorCode());
    }

    @Test
    void rejectsNullUuid() {
        assertThrows(NullPointerException.class, () -> OrganizationId.of((UUID) null));
    }
}
