package com.btvn.ex5.validator;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class IdValidator implements ConstraintValidator<IValidIdDoctor, String> {
    @Override
    public boolean isValid(String string, ConstraintValidatorContext constraintValidatorContext) {
        if  (string == null) {
            return true;
        }
        return string.startsWith("BS_");
    }
}
