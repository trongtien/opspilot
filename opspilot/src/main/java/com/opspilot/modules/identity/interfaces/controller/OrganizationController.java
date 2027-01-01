package com.opspilot.modules.identity.interfaces.controller;

import java.util.UUID;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.opspilot.core.ApiResponses;
import com.opspilot.core.ResponseDTO;
import com.opspilot.modules.identity.interactors.ChangeStatusOrganizationIntoractor;
import com.opspilot.modules.identity.interactors.CreateOrganizationIntoractor;
import com.opspilot.modules.identity.interactors.FindOneOrganizationIntoractor;
import com.opspilot.modules.identity.interactors.UpdateOrganizationIntoractor;
import com.opspilot.modules.identity.interfaces.mapper.OrganizationApiMapper;
import com.opspilot.modules.identity.interfaces.request.ChangeStatusOrganizationRequest;
import com.opspilot.modules.identity.interfaces.request.CreateOrganizationRequest;
import com.opspilot.modules.identity.interfaces.request.UpdateOrganizationRequest;
import com.opspilot.modules.identity.models.Organization;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/organizations")
public class OrganizationController {
    private final FindOneOrganizationIntoractor findOneOrganizationIntoractor;
    private final CreateOrganizationIntoractor createOrganizationIntoractor;
    private final UpdateOrganizationIntoractor updateOrganizationIntoractor;
    private final ChangeStatusOrganizationIntoractor changeStatusOrganizationIntoractor;
    private final OrganizationApiMapper organizationApiMapper;

    public OrganizationController(
            OrganizationApiMapper organizationApiMapper,
            ChangeStatusOrganizationIntoractor changeStatusOrganizationIntoractor,
            FindOneOrganizationIntoractor findOneOrganizationIntoractor,
            UpdateOrganizationIntoractor updateOrganizationIntoractor,
            CreateOrganizationIntoractor createOrganizationIntoractor) {
        this.findOneOrganizationIntoractor = findOneOrganizationIntoractor;
        this.createOrganizationIntoractor = createOrganizationIntoractor;
        this.updateOrganizationIntoractor = updateOrganizationIntoractor;
        this.changeStatusOrganizationIntoractor = changeStatusOrganizationIntoractor;
        this.organizationApiMapper = organizationApiMapper;
    }

    @GetMapping("/{id}")
    public ResponseDTO<?> getById(@PathVariable("id") UUID id) {
        var cmd = organizationApiMapper.toCommand(id);
        Organization result = findOneOrganizationIntoractor.execute(cmd);

        return ApiResponses.Ok(organizationApiMapper.toResponse(result));
    }

    @GetMapping("/{slug}")
    public ResponseDTO<?> getBySlug(@PathVariable("slug") String slug) {
        var cmd = organizationApiMapper.toCommand(slug);
        Organization result = findOneOrganizationIntoractor.execute(cmd);

        return ApiResponses.Ok(organizationApiMapper.toResponse(result));
    }

    @PostMapping()
    public ResponseDTO<?> create(@Valid @RequestBody CreateOrganizationRequest request) {
        var cmd = organizationApiMapper.toCommand(request);
        Organization result = createOrganizationIntoractor.execute(cmd);

        return ApiResponses.Ok(organizationApiMapper.toResponse(result));
    }

    @PutMapping("/{id}")
    public ResponseDTO<?> update(@PathVariable("id") UUID id, @Valid @RequestBody UpdateOrganizationRequest request) {
        var cmd = organizationApiMapper.toCommand(id, request);
        Organization result = updateOrganizationIntoractor.execute(cmd);

        return ApiResponses.Ok(organizationApiMapper.toResponse(result));
    }

    @PutMapping("/{id}/change-status")
    public ResponseDTO<?> changeStatus(@PathVariable("id") UUID id,
            @Valid @RequestBody ChangeStatusOrganizationRequest request) {
        var cmd = organizationApiMapper.toCommand(id, request);
        Boolean result = changeStatusOrganizationIntoractor.execute(cmd);

        return ApiResponses.Ok(result);
    }
}
