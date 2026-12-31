package com.opspilot.modules.identity.interactors;

import com.opspilot.modules.identity.persistence.datasource.OrganizationDataSource;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.opspilot.core.BusinessException;
import com.opspilot.core.BusinessInteractor;
import com.opspilot.core.DateTimeService;
import com.opspilot.core.ErrorCodeEnum;
import com.opspilot.modules.identity.command.CreateOrganizationCommand;
import com.opspilot.modules.identity.models.Organization;
import com.opspilot.modules.identity.models.OrganizationId;
import com.opspilot.modules.identity.models.OrganizationName;
import com.opspilot.modules.identity.models.OrganizationSlug;
import com.opspilot.modules.identity.port.OrganizationRepository;


@Service
public class CreateOrganizationIntoractor extends BusinessInteractor<Organization,CreateOrganizationCommand>{

    private final OrganizationDataSource organizationDataSource;
    private final DateTimeService dateTimeService;
    private final OrganizationRepository organizationRepository;

    public CreateOrganizationIntoractor(
        DateTimeService dateTimeService,
        OrganizationRepository organizationRepository, OrganizationDataSource organizationDataSource
    ) {
        this.dateTimeService = dateTimeService;
        this.organizationRepository = organizationRepository;
        this.organizationDataSource = organizationDataSource;
    }


    @Override
    @Transactional
	public Organization execute(CreateOrganizationCommand cmd) {
        var slug = OrganizationSlug.of(cmd.slug());

        if(organizationDataSource.existsBySlug(slug)) {
            throw new BusinessException(
                ErrorCodeEnum.BAD_REQUEST,
               "Organization already exists with slug: " + slug.value()
            );
        }


        Organization organization = Organization.create(
            OrganizationId.generator(),
            OrganizationName.of(cmd.name()),
            slug,
            cmd.description(),
            dateTimeService.datetimeNow()
        );
        try {
            organization = organizationRepository.save(organization);
            return organization;
        } catch (Exception e) {
            throw new BusinessException(ErrorCodeEnum.INTERNAL, "", e.getCause());
        }
	}
}
