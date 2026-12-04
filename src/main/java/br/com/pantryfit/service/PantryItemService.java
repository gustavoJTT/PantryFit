package br.com.pantryfit.service;

import br.com.pantryfit.dto.PantryItemRequest;
import br.com.pantryfit.dto.PantryItemResponse;
import br.com.pantryfit.entity.PantryItem;
import br.com.pantryfit.entity.StockMovement;
import br.com.pantryfit.entity.StockMovementType;
import br.com.pantryfit.entity.User;
import br.com.pantryfit.exception.ConflictException;
import br.com.pantryfit.exception.ResourceNotFoundException;
import br.com.pantryfit.repository.MealItemRepository;
import br.com.pantryfit.repository.PantryItemRepository;
import java.math.BigDecimal;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class PantryItemService {

    private static final String ITEM_NOT_FOUND = "Pantry item not found";

    private final PantryItemRepository pantryItemRepository;
    private final MealItemRepository mealItemRepository;
    private final UserService userService;

    public PantryItemService(
            PantryItemRepository pantryItemRepository,
            MealItemRepository mealItemRepository,
            UserService userService) {
        this.pantryItemRepository = pantryItemRepository;
        this.mealItemRepository = mealItemRepository;
        this.userService = userService;
    }

    @Transactional
    public PantryItemResponse create(String username, PantryItemRequest request) {
        User user = userService.getRequiredUser(username);
        PantryItem item = new PantryItem(
                request.name().trim(),
                request.category().trim(),
                request.unit(),
                request.quantity(),
                request.minimumQuantity());
        applyNutrition(item, request);
        user.addPantryItem(item);

        if (request.quantity().signum() > 0) {
            item.addStockMovement(new StockMovement(
                    StockMovementType.ENTRY,
                    request.quantity(),
                    "Initial stock"));
        }

        return toResponse(pantryItemRepository.save(item));
    }

    @Transactional(readOnly = true)
    public List<PantryItemResponse> findAll(String username) {
        User user = userService.getRequiredUser(username);
        return pantryItemRepository.findAllByUserIdOrderByNameAsc(user.getId())
                .stream()
                .map(this::toResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public PantryItemResponse findById(String username, Long itemId) {
        User user = userService.getRequiredUser(username);
        PantryItem item = pantryItemRepository.findByIdAndUserId(itemId, user.getId())
                .orElseThrow(() -> new ResourceNotFoundException(ITEM_NOT_FOUND));
        return toResponse(item);
    }

    @Transactional
    public PantryItemResponse update(
            String username,
            Long itemId,
            PantryItemRequest request) {
        User user = userService.getRequiredUser(username);
        PantryItem item = pantryItemRepository
                .findOwnedByIdForUpdate(itemId, user.getId())
                .orElseThrow(() -> new ResourceNotFoundException(ITEM_NOT_FOUND));

        updateStock(item, request.quantity());
        item.setName(request.name().trim());
        item.setCategory(request.category().trim());
        item.setUnit(request.unit());
        item.setMinimumQuantity(request.minimumQuantity());
        applyNutrition(item, request);
        return toResponse(pantryItemRepository.save(item));
    }

    @Transactional
    public void delete(String username, Long itemId) {
        User user = userService.getRequiredUser(username);
        PantryItem item = pantryItemRepository.findByIdAndUserId(itemId, user.getId())
                .orElseThrow(() -> new ResourceNotFoundException(ITEM_NOT_FOUND));
        if (mealItemRepository.existsByPantryItemId(itemId)) {
            throw new ConflictException(
                    "Pantry item cannot be deleted because it is used by a meal");
        }
        pantryItemRepository.delete(item);
    }

    private void updateStock(PantryItem item, BigDecimal targetQuantity) {
        BigDecimal difference = targetQuantity.subtract(item.getQuantity());
        if (difference.signum() == 0) {
            return;
        }
        item.addStockMovement(new StockMovement(
                StockMovementType.ADJUSTMENT,
                difference.abs(),
                adjustmentReason(item.getQuantity(), targetQuantity)));
        item.setQuantity(targetQuantity);
    }

    private String adjustmentReason(BigDecimal previous, BigDecimal target) {
        return "Stock adjusted from " + previous.toPlainString()
                + " to " + target.toPlainString();
    }

    private void applyNutrition(PantryItem item, PantryItemRequest request) {
        item.setCaloriesPer100g(request.caloriesPer100g());
        item.setProteinsPer100g(request.proteinsPer100g());
        item.setCarbohydratesPer100g(request.carbohydratesPer100g());
        item.setFatsPer100g(request.fatsPer100g());
        item.setFibersPer100g(request.fibersPer100g());
    }

    private PantryItemResponse toResponse(PantryItem item) {
        return new PantryItemResponse(
                item.getId(),
                item.getName(),
                item.getCategory(),
                item.getUnit(),
                item.getQuantity(),
                item.getMinimumQuantity(),
                item.getCaloriesPer100g(),
                item.getProteinsPer100g(),
                item.getCarbohydratesPer100g(),
                item.getFatsPer100g(),
                item.getFibersPer100g());
    }
}
