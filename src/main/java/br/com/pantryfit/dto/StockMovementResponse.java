package br.com.pantryfit.dto;

import br.com.pantryfit.domain.StockMovementType;
import java.math.BigDecimal;
import java.time.Instant;

public record StockMovementResponse(
        Long id,
        Long pantryItemId,
        StockMovementType type,
        BigDecimal quantity,
        String reason,
        Instant occurredAt) {
}
