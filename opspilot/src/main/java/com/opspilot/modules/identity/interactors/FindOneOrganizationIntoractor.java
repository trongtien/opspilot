package com.opspilot.modules.identity.interactors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.opspilot.core.BusinessException;
import com.opspilot.core.BusinessInteractor;
import com.opspilot.core.ErrorCodeEnum;
import com.opspilot.modules.identity.command.FindOneOrganizationCommand;
import com.opspilot.modules.identity.models.Organization;
import com.opspilot.modules.identity.models.OrganizationId;
import com.opspilot.modules.identity.models.OrganizationSlug;
import com.opspilot.modules.identity.port.OrganizationRepository;

@Service
public class FindOneOrganizationIntoractor extends BusinessInteractor<Organization, FindOneOrganizationCommand>{
    private final OrganizationRepository organizationRepository;

    public FindOneOrganizationIntoractor(
        OrganizationRepository organizationRepository
    ) {
        this.organizationRepository = organizationRepository;
    }

	@Override
    @Transactional(readOnly = true)
	public Organization execute(FindOneOrganizationCommand cmd) {
        cmd.validate();
        var organization = this.loadDataSource(cmd);

        return organization;
	}

    private Organization loadDataSource(FindOneOrganizationCommand cmd) {
        if (cmd.isWithId()) {
            return organizationRepository.findById(OrganizationId.of(cmd.id()))
                .orElseThrow(this::organizationNotFound);
        }

        if (cmd.isWithSlug()) {
            return organizationRepository.findBySlug(OrganizationSlug.of(cmd.slug()))
                .orElseThrow(this::organizationNotFound);
        }

        return organizationRepository
            .findByIdAndSlug(OrganizationId.of(cmd.id()), OrganizationSlug.of(cmd.slug()))
            .orElseThrow(this::organizationNotFound);
    }

    private BusinessException organizationNotFound() {
        return new BusinessException(ErrorCodeEnum.NOT_FOUND, "Organization not found");
    }
}
