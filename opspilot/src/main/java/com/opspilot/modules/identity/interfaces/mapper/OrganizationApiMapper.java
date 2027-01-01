package com.opspilot.modules.identity.interfaces.mapper;

import java.util.UUID;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.opspilot.modules.identity.command.ChangeStatusOrganizationCommand;
import com.opspilot.modules.identity.command.CreateOrganizationCommand;
import com.opspilot.modules.identity.command.FindOneOrganizationCommand;
import com.opspilot.modules.identity.command.UpdateOrganizationCommand;
import com.opspilot.modules.identity.interfaces.request.ChangeStatusOrganizationRequest;
import com.opspilot.modules.identity.interfaces.request.CreateOrganizationRequest;
import com.opspilot.modules.identity.interfaces.request.UpdateOrganizationRequest;
import com.opspilot.modules.identity.interfaces.response.OrganizationResponse;
import com.opspilot.modules.identity.models.Organization;

@Mapper(componentModel = "spring")
public interface OrganizationApiMapper {

    CreateOrganizationCommand toCommand(
            CreateOrganizationRequest request
    );

    ChangeStatusOrganizationCommand toCommand(UUID id, ChangeStatusOrganizationRequest request);
    UpdateOrganizationCommand toCommand(UUID id, UpdateOrganizationRequest request);
    FindOneOrganizationCommand toCommand(UUID id);
    FindOneOrganizationCommand toCommand(String slug);
    FindOneOrganizationCommand toCommand(UUID id, String slug);

    @Mapping(target = "id", expression = "java(organization.getId().value())")
    @Mapping(target = "slug", expression = "java(organization.getSlug().value())")
    @Mapping(target = "name", expression = "java(organization.getName().value())")
    @Mapping(target = "status", expression = "java(organization.getStatus().name())")
    OrganizationResponse toResponse(Organization organization);
}
