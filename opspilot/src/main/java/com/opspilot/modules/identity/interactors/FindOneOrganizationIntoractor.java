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
public class FindOneOrganizationIntoractor extends  BusinessInteractor<Organization, FindOneOrganizationCommand>{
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
        Organization organization;
        OrganizationId id;
        OrganizationSlug slug;
        try {
            if(cmd.isWithId()) {
                id = OrganizationId.of(cmd.id());
                organization = organizationRepository.findById(id).orElseThrow(() -> assertEmptyValue());
            } else if(cmd.isWithSlug()) {
                slug = OrganizationSlug.of(cmd.slug());
                organization = organizationRepository.findBySlug(slug).orElseThrow(() -> assertEmptyValue());
            } else {
                id = OrganizationId.of(cmd.id());
                slug = OrganizationSlug.of(cmd.slug());
                organization = organizationRepository.findByIdAndSlug(id, slug).orElseThrow(() -> assertEmptyValue());
            }
        } catch (Exception e) {
            throw new BusinessException(ErrorCodeEnum.INTERNAL,  null, e); 
        }

        return organization;
    }

    private BusinessException assertEmptyValue() {
        return new BusinessException(ErrorCodeEnum.BAD_REQUEST, "Can not query organization"); 
    }
}