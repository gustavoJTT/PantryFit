package br.com.pantryfit.dto;

import br.com.pantryfit.domain.MeasurementUnit;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;

public record PantryItemRequest(
        @NotBlank @Size(max = 255) String name,
        @NotBlank @Size(max = 255) String category,
        @NotNull MeasurementUnit unit,
        @NotNull @DecimalMin("0") @Digits(integer = 9, fraction = 3) BigDecimal quantity,
        @NotNull @DecimalMin("0")
        @Digits(integer = 9, fraction = 3) BigDecimal minimumQuantity,
        @DecimalMin("0") @Digits(integer = 8, fraction = 2) BigDecimal caloriesPer100g,
        @DecimalMin("0") @Digits(integer = 8, fraction = 2) BigDecimal proteinsPer100g,
        @DecimalMin("0") @Digits(integer = 8, fraction = 2) BigDecimal carbohydratesPer100g,
        @DecimalMin("0") @Digits(integer = 8, fraction = 2) BigDecimal fatsPer100g,
        @DecimalMin("0") @Digits(integer = 8, fraction = 2) BigDecimal fibersPer100g) {
}
