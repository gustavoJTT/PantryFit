package br.com.pantryfit.dto;

import br.com.pantryfit.domain.MeasurementUnit;
import java.math.BigDecimal;

public record PantryItemResponse(
        Long id,
        String name,
        String category,
        MeasurementUnit unit,
        BigDecimal quantity,
        BigDecimal minimumQuantity,
        BigDecimal caloriesPer100g,
        BigDecimal proteinsPer100g,
        BigDecimal carbohydratesPer100g,
        BigDecimal fatsPer100g,
        BigDecimal fibersPer100g) {
}
