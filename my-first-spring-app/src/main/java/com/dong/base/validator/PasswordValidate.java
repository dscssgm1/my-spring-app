package com.dong.base.validator;

import com.dong.base.businessexception.BusinessException;
import com.dong.base.businessexception.ErrorCode;
import org.springframework.stereotype.Component;

@Component
public class PasswordValidate implements Validator{
	public void validate(String email, String password, String name) {
        if (!password.matches("^.{6,20}$")) {
            throw new BusinessException(ErrorCode.DATA_INVALID, password);
        }
    }
}