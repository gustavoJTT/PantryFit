package br.com.pantryfit.service;

import br.com.pantryfit.dto.StockMovementRequest;
import br.com.pantryfit.dto.StockMovementResponse;
import br.com.pantryfit.entity.PantryItem;
import br.com.pantryfit.entity.StockMovement;
import br.com.pantryfit.entity.StockMovementType;
import br.com.pantryfit.entity.User;
import br.com.pantryfit.exception.BadRequestException;
import br.com.pantryfit.exception.ResourceNotFoundException;
import br.com.pantryfit.repository.PantryItemRepository;
import br.com.pantryfit.repository.StockMovementRepository;
import java.math.BigDecimal;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class StockMovementService {

    private static final String ITEM_NOT_FOUND = "Pantry item not found";

    private final PantryItemRepository pantryItemRepository;
    private final StockMovementRepository stockMovementRepository;
    private final UserService userService;

    public StockMovementService(
            PantryItemRepository pantryItemRepository,
            StockMovementRepository stockMovementRepository,
            UserService userService) {
        this.pantryItemRepository = pantryItemRepository;
        this.stockMovementRepository = stockMovementRepository;
        this.userService = userService;
    }

    @Transactional
    public StockMovementResponse addMovement(
            String username,
            Long pantryItemId,
            StockMovementRequest request) {
        User user = userService.getRequiredUser(username);
        PantryItem item = pantryItemRepository
                .findOwnedByIdForUpdate(pantryItemId, user.getId())
                .orElseThrow(() -> new ResourceNotFoundException(ITEM_NOT_FOUND));

        StockMovement movement = applyMovement(item, request);
        item.addStockMovement(movement);
        return toResponse(stockMovementRepository.save(movement));
    }

    @Transactional(readOnly = true)
    public List<StockMovementResponse> findHistory(
            String username,
            Long pantryItemId) {
        User user = userService.getRequiredUser(username);
        PantryItem item = pantryItemRepository.findByIdAndUserId(pantryItemId, user.getId())
                .orElseThrow(() -> new ResourceNotFoundException(ITEM_NOT_FOUND));

        return stockMovementRepository
                .findAllByPantryItemIdOrderByOccurredAtDescIdDesc(item.getId())
                .stream()
                .map(this::toResponse)
                .toList();
    }

    private StockMovement applyMovement(
            PantryItem item,
            StockMovementRequest request) {
        BigDecimal quantity = request.quantity();
        StockMovementType type = request.type();
        if (type == StockMovementType.MEAL_CONSUMPTION) {
            throw new BadRequestException(
                    "Meal consumption movements are created with a meal");
        }
        if (type != StockMovementType.ADJUSTMENT && quantity.signum() == 0) {
            throw new BadRequestException("Movement quantity must be greater than zero");
        }

        switch (type) {
            case ENTRY:
                item.setQuantity(item.getQuantity().add(quantity));
                break;
            case WITHDRAWAL:
                if (item.getQuantity().compareTo(quantity) < 0) {
                    throw new BadRequestException("Insufficient stock");
                }
                item.setQuantity(item.getQuantity().subtract(quantity));
                break;
            case ADJUSTMENT:
                BigDecimal previousQuantity = item.getQuantity();
                BigDecimal difference = quantity.subtract(previousQuantity).abs();
                if (difference.signum() == 0) {
                    throw new BadRequestException("Adjustment must change the stock quantity");
                }
                quantity = difference;
                item.setQuantity(request.quantity());
                return new StockMovement(
                        type,
                        quantity,
                        adjustmentReason(previousQuantity, request.quantity(), request.reason()));
            default:
                throw new BadRequestException("Unsupported stock movement");
        }
        return new StockMovement(type, quantity, request.reason());
    }

    private String adjustmentReason(
            BigDecimal previous,
            BigDecimal target,
            String reason) {
        String movement = "Stock adjusted from " + previous.toPlainString()
                + " to " + target.toPlainString();
        return reason == null || reason.isBlank() ? movement : movement + ": " + reason;
    }

    private StockMovementResponse toResponse(StockMovement movement) {
        return new StockMovementResponse(
                movement.getId(),
                movement.getPantryItem().getId(),
                movement.getType(),
                movement.getQuantity(),
                movement.getReason(),
                movement.getOccurredAt());
    }
}
