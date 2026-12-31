package com.opspilot.modules.identity.interactors;

import org.springframework.stereotype.Service;

import com.opspilot.core.BusinessInteractor;
import com.opspilot.modules.identity.command.FindOneOrganizationCommand;
import com.opspilot.modules.identity.models.Organization;
import com.opspilot.modules.identity.port.OrganizationRepository;

@Service
public class FindOneOrganizationIntoractor extends  BusinessInteractor<Organization, FindOneOrganizationCommand>{
    private final OrganizationRepository organizationRepository;

    public FindOneOrganizationIntoractor(
        OrganizationRepository organizationRepository
    ) {
        this.organizationRepository = organizationRepository;
    }

	@Override
	public Organization execute(FindOneOrganizationCommand cmd) {
		throw new UnsupportedOperationException("Unimplemented method 'execute'");
	}
}