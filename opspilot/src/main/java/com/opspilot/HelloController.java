package com.opspilot;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.opspilot.core.ErrorCodeEnum;
import com.opspilot.core.MetadataDTO;
import com.opspilot.core.ResponseDTO;
import com.opspilot.exceptions.BusinessException;

@RestController
public class HelloController {
    @Autowired
    NamedParameterJdbcTemplate jdbcTemplate;

    @RequestMapping("/")
    ResponseDTO<?> hello() {
        return ResponseDTO.builder().data("helo work").meta(MetadataDTO.success()).build();
    }


    @RequestMapping("/internal-error")
    ResponseDTO<?> internalError() {
        throw new BusinessException(ErrorCodeEnum.INTERNAL);
    }

    @RequestMapping("/bad-request-error")
    ResponseDTO<?> badRequestError() {
        throw new BusinessException(ErrorCodeEnum.BAD_REQUEST);
    }

    @RequestMapping("/validate-request-error")
    ResponseDTO<?> validateRequestError() {
        throw new BusinessException(ErrorCodeEnum.VALIDATION);
    }

}
