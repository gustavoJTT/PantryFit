package br.com.pantryfit.controller;

import br.com.pantryfit.dto.StockMovementRequest;
import br.com.pantryfit.dto.StockMovementResponse;
import br.com.pantryfit.service.StockMovementService;
import jakarta.validation.Valid;
import java.security.Principal;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/pantry-items/{itemId}/movements")
public class StockMovementController {

    private final StockMovementService stockMovementService;

    public StockMovementController(StockMovementService stockMovementService) {
        this.stockMovementService = stockMovementService;
    }

    @PostMapping
    public ResponseEntity<StockMovementResponse> create(
            Principal principal,
            @PathVariable Long itemId,
            @Valid @RequestBody StockMovementRequest request) {
        StockMovementResponse response =
                stockMovementService.addMovement(principal.getName(), itemId, request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping
    public List<StockMovementResponse> findHistory(
            Principal principal,
            @PathVariable Long itemId) {
        return stockMovementService.findHistory(principal.getName(), itemId);
    }
}
