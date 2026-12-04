package br.com.pantryfit.dto;

import br.com.pantryfit.domain.StockMovementType;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;

public record StockMovementRequest(
        @NotNull StockMovementType type,
        @NotNull @DecimalMin("0") @Digits(integer = 9, fraction = 3) BigDecimal quantity,
        @Size(max = 255) String reason) {
}
