package com.opspilot.modules.identity.interactors;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowableOfType;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.util.Optional;
import java.util.UUID;

import org.junit.jupiter.api.Test;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.opspilot.core.BusinessException;
import com.opspilot.core.ErrorCodeEnum;
import com.opspilot.core.GlobalExceptionHandler;
import com.opspilot.modules.identity.command.FindOneOrganizationCommand;
import com.opspilot.modules.identity.port.OrganizationRepository;

class FindOneOrganizationErrorTest {
    private final OrganizationRepository repository = mock(OrganizationRepository.class);
    private final FindOneOrganizationIntoractor interactor = new FindOneOrganizationIntoractor(repository);

    @Test
    void returnsNotFoundWhenOrganizationDoesNotExist() {
        when(repository.findById(any())).thenReturn(Optional.empty());

        assertThat(errorCodeFor(UUID.randomUUID().toString())).isEqualTo(ErrorCodeEnum.NOT_FOUND);
    }

    @Test
    void returnsBadRequestWhenIdIsMalformed() {
        assertThat(errorCodeFor("not-a-uuid")).isEqualTo(ErrorCodeEnum.BAD_REQUEST);
    }

    @Test
    void mapsInvalidHttpInputToBadRequest() throws Exception {
        var mvc = MockMvcBuilders.standaloneSetup(new ProbeController())
                .setControllerAdvice(new GlobalExceptionHandler())
                .build();

        mvc.perform(get("/probe/not-a-uuid")).andExpect(status().isBadRequest());
        mvc.perform(post("/probe").contentType(MediaType.APPLICATION_JSON).content("{bad"))
                .andExpect(status().isBadRequest());
    }

    private ErrorCodeEnum errorCodeFor(String id) {
        return catchThrowableOfType(BusinessException.class,
                () -> interactor.execute(new FindOneOrganizationCommand(id, null))).getErrorCode();
    }

    record Body(String name) {
    }

    @RestController
    static class ProbeController {
        @GetMapping("/probe/{id}")
        String get(@PathVariable("id") UUID id) {
            return id.toString();
        }

        @PostMapping("/probe")
        String post(@RequestBody Body body) {
            return body.name();
        }
    }
}
