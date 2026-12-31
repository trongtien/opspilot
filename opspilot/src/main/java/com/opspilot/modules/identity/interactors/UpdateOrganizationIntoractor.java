package com.opspilot.modules.identity.interactors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.opspilot.core.BusinessException;
import com.opspilot.core.BusinessInteractor;
import com.opspilot.core.DateTimeService;
import com.opspilot.core.ErrorCodeEnum;
import com.opspilot.modules.identity.command.UpdateOrganizationCommand;
import com.opspilot.modules.identity.models.Organization;
import com.opspilot.modules.identity.models.OrganizationId;
import com.opspilot.modules.identity.models.OrganizationName;
import com.opspilot.modules.identity.port.OrganizationRepository;

@Service
public class UpdateOrganizationIntoractor extends BusinessInteractor<Organization, UpdateOrganizationCommand> {
    private final OrganizationRepository organizationRepository;
    private final DateTimeService dateTimeService;
	public UpdateOrganizationIntoractor(OrganizationRepository organizationRepository, DateTimeService dateTimeService) {
        this.organizationRepository = organizationRepository;
        this.dateTimeService = dateTimeService;
	}

	@Override
    @Transactional
	public Organization execute(UpdateOrganizationCommand cmd) {
        var id = OrganizationId.of(cmd.id());
        var organization = organizationRepository.findById(id).orElseThrow(
            () -> new BusinessException(ErrorCodeEnum.BAD_REQUEST, "Organization id can not exist")
        );
        var name  = OrganizationName.of(cmd.name());

        try {
            organization.update(name, cmd.description(), dateTimeService.datetimeNow());
            return organization;
        } catch (Exception e) {
            throw new BusinessException(ErrorCodeEnum.INTERNAL, "", e.getCause());
        }
	}
}
