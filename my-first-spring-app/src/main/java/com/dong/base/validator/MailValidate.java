package com.dong.base.validator;

import com.dong.base.businessexception.BusinessException;
import com.dong.base.businessexception.ErrorCode;
import org.springframework.stereotype.Component;

@Component
public class MailValidate implements Validator{
	public void validate(String email, String password, String name) {
        if (!email.matches("^[a-z0-9]+@[a-z0-9]+\\.[a-z]{2,10}$")) {
            throw new BusinessException(ErrorCode.DATA_INVALID, email);
        }
    }
}