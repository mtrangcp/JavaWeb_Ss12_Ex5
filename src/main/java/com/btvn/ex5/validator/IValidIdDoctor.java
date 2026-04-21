package com.btvn.ex5.validator;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target({ElementType.FIELD, ElementType.TYPE})
@Retention(RetentionPolicy.RUNTIME)
@Constraint(validatedBy = IdValidator.class)
public @interface IValidIdDoctor {
    String message() default "Mã bác sĩ phải bắt đầu bằng 'BS_' !";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};


}
