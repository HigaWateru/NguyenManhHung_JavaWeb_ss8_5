package demo.ss8_5.dto;

import demo.ss8_5.annotation.ValidDate;
import demo.ss8_5.annotation.ValidPrice;
import jakarta.validation.constraints.*;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

@ValidPrice
@ValidDate
public class TourDto {
    @NotBlank
    @Pattern(regexp = "^(VN|INT)_\\d{5}$", message = "Mã tour phải dạng VN_12345 hoặc INT_12345")
    private String tourCode;

    @NotNull
    @Positive
    private Double adultPrice;

    @NotNull
    @Positive
    private Double childPrice;

    @NotNull
    @FutureOrPresent
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate startDate;

    public String getTourCode() {
        return tourCode;
    }

    public void setTourCode(String tourCode) {
        this.tourCode = tourCode;
    }

    public Double getAdultPrice() {
        return adultPrice;
    }

    public void setAdultPrice(Double adultPrice) {
        this.adultPrice = adultPrice;
    }

    public Double getChildPrice() {
        return childPrice;
    }

    public void setChildPrice(Double childPrice) {
        this.childPrice = childPrice;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
    }

    @NotNull
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate endDate;
}