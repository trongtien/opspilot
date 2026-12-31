package com.opspilot.modules.identity.interactors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.opspilot.core.BusinessException;
import com.opspilot.core.BusinessInteractor;
import com.opspilot.core.ErrorCodeEnum;
import com.opspilot.modules.identity.command.ChangeStatusOrganizationCommand;
import com.opspilot.modules.identity.models.OrganizationId;
import com.opspilot.modules.identity.models.OrganizationStatus;
import com.opspilot.modules.identity.port.OrganizationRepository;

@Service
public class ChangeStatusOrganizationIntoractor extends BusinessInteractor<Boolean, ChangeStatusOrganizationCommand> {
    private final OrganizationRepository organizationRepository;

    public ChangeStatusOrganizationIntoractor(
        OrganizationRepository organizationRepository
    ) {
        this.organizationRepository = organizationRepository;
    }

    @Override
    @Transactional
    public Boolean execute(ChangeStatusOrganizationCommand cmd) {
        OrganizationId id = OrganizationId.of(cmd.id());
        var organization = organizationRepository.findById(id).orElseThrow(() ->
            new BusinessException(ErrorCodeEnum.BAD_REQUEST, "Organization id can not exist")
        );

        organization.changeStatus(OrganizationStatus.of(cmd.status()));

        try {
            return organizationRepository.update(id, organization) > 0;
        } catch (Exception e) {
            throw new BusinessException(
                ErrorCodeEnum.INTERNAL,
                "Failed change status value",
                e
            );
        }
    }
}