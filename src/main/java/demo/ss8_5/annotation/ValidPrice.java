package demo.ss8_5.annotation;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.*;

@Documented
@Constraint(validatedBy = PriceValidator.class)
@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
public @interface ValidPrice {
    String message() default "Giá trẻ em phải thấp hơn giá người lớn";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}