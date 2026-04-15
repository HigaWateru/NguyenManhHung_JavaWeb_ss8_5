package demo.ss8_5.annotation;

import demo.ss8_5.dto.TourDto;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class PriceValidator implements ConstraintValidator<ValidPrice, TourDto> {

    @Override
    public boolean isValid(TourDto dto, ConstraintValidatorContext context) {
        if (dto == null) return true;
        if (dto.getAdultPrice() == null || dto.getChildPrice() == null) return true;
        if (dto.getChildPrice() > dto.getAdultPrice()) {
            context.disableDefaultConstraintViolation();
            context.buildConstraintViolationWithTemplate("Giá trẻ em phải thấp hơn giá người lớn").addPropertyNode("childPrice").addConstraintViolation();
            return false;
        }
        return true;
    }
}