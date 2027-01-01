package com.opspilot.modules.identity.interactors;

import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.opspilot.core.BusinessException;
import com.opspilot.core.BusinessInteractor;
import com.opspilot.core.ErrorCodeEnum;
import com.opspilot.modules.identity.models.OrganizationId;
import com.opspilot.modules.identity.models.OrganizationStatus;
import com.opspilot.modules.identity.port.OrganizationRepository;

@Service
public class DeleteOrganizationIntoractor extends BusinessInteractor<Boolean, UUID> {
    private final OrganizationRepository organizationRepository;

    public DeleteOrganizationIntoractor(
        OrganizationRepository organizationRepository
    ) {
        this.organizationRepository = organizationRepository;
    }

    @Override
    @Transactional
    public Boolean execute(UUID uuid) {
        OrganizationId id = OrganizationId.of(uuid);
        var organization = organizationRepository.findById(id).orElseThrow(() ->
            new BusinessException(ErrorCodeEnum.BAD_REQUEST, "Organization id can not exist")
        );

        organization.changeStatus(OrganizationStatus.DELETED);

        try {
            return organizationRepository.update(id, organization) > 0;
        } catch (Exception e) {
            throw new BusinessException(
                ErrorCodeEnum.INTERNAL,
                "Failed organization delete",
                e
            );
        }
    }
}
