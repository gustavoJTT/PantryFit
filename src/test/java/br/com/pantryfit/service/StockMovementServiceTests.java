package br.com.pantryfit.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import br.com.pantryfit.dto.StockMovementRequest;
import br.com.pantryfit.entity.MeasurementUnit;
import br.com.pantryfit.entity.PantryItem;
import br.com.pantryfit.entity.StockMovement;
import br.com.pantryfit.entity.StockMovementType;
import br.com.pantryfit.entity.User;
import br.com.pantryfit.exception.BadRequestException;
import br.com.pantryfit.repository.PantryItemRepository;
import br.com.pantryfit.repository.StockMovementRepository;
import java.math.BigDecimal;
import java.util.Optional;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class StockMovementServiceTests {

    @Mock
    private PantryItemRepository pantryItemRepository;

    @Mock
    private StockMovementRepository stockMovementRepository;

    @Mock
    private UserService userService;

    private StockMovementService stockMovementService;
    private PantryItem pantryItem;

    @BeforeEach
    void setUp() {
        stockMovementService = new StockMovementService(
                pantryItemRepository,
                stockMovementRepository,
                userService);
        pantryItem = new PantryItem(
                "Rice",
                "Grains",
                MeasurementUnit.GRAM,
                BigDecimal.valueOf(100),
                BigDecimal.ZERO);
        when(userService.getRequiredUser("test"))
                .thenReturn(new User("test", "hash", "Test"));
        when(pantryItemRepository.findOwnedByIdForUpdate(1L, null))
                .thenReturn(Optional.of(pantryItem));
    }

    @Test
    void entryAddsToStock() {
        when(stockMovementRepository.save(any(StockMovement.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));
        stockMovementService.addMovement(
                "test",
                1L,
                new StockMovementRequest(
                        StockMovementType.ENTRY,
                        BigDecimal.valueOf(25),
                        "Purchase"));

        assertEquals(BigDecimal.valueOf(125), pantryItem.getQuantity());
    }

    @Test
    void withdrawalRejectsInsufficientStockWithoutChangingBalance() {
        assertThrows(
                BadRequestException.class,
                () -> stockMovementService.addMovement(
                        "test",
                        1L,
                        new StockMovementRequest(
                                StockMovementType.WITHDRAWAL,
                                BigDecimal.valueOf(101),
                                "Withdrawal")));

        assertEquals(BigDecimal.valueOf(100), pantryItem.getQuantity());
    }

    @Test
    void adjustmentSetsStockToRequestedBalance() {
        when(stockMovementRepository.save(any(StockMovement.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));
        stockMovementService.addMovement(
                "test",
                1L,
                new StockMovementRequest(
                        StockMovementType.ADJUSTMENT,
                        BigDecimal.ZERO,
                        "Inventory count"));

        assertEquals(BigDecimal.ZERO, pantryItem.getQuantity());
    }

    @Test
    void mealConsumptionCannotBeSubmittedAsManualMovement() {
        assertThrows(
                BadRequestException.class,
                () -> stockMovementService.addMovement(
                        "test",
                        1L,
                        new StockMovementRequest(
                                StockMovementType.MEAL_CONSUMPTION,
                                BigDecimal.ONE,
                                "Meal")));
    }

    @Test
    void entryRejectsZeroQuantity() {
        assertThrows(
                BadRequestException.class,
                () -> stockMovementService.addMovement(
                        "test",
                        1L,
                        new StockMovementRequest(
                                StockMovementType.ENTRY,
                                BigDecimal.ZERO,
                                "Zero")));
    }

    @Test
    void adjustmentRejectsUnchangedBalance() {
        assertThrows(
                BadRequestException.class,
                () -> stockMovementService.addMovement(
                        "test",
                        1L,
                        new StockMovementRequest(
                                StockMovementType.ADJUSTMENT,
                                BigDecimal.valueOf(100),
                                "No change")));
    }
}
