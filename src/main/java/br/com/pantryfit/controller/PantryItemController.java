package br.com.pantryfit.controller;

import br.com.pantryfit.dto.PantryItemRequest;
import br.com.pantryfit.dto.PantryItemResponse;
import br.com.pantryfit.service.PantryItemService;
import jakarta.validation.Valid;
import java.security.Principal;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/pantry-items")
public class PantryItemController {

    private final PantryItemService pantryItemService;

    public PantryItemController(PantryItemService pantryItemService) {
        this.pantryItemService = pantryItemService;
    }

    @PostMapping
    public ResponseEntity<PantryItemResponse> create(
            Principal principal,
            @Valid @RequestBody PantryItemRequest request) {
        PantryItemResponse response =
                pantryItemService.create(principal.getName(), request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping
    public List<PantryItemResponse> findAll(Principal principal) {
        return pantryItemService.findAll(principal.getName());
    }

    @GetMapping("/{itemId}")
    public PantryItemResponse findById(
            Principal principal,
            @PathVariable Long itemId) {
        return pantryItemService.findById(principal.getName(), itemId);
    }

    @PutMapping("/{itemId}")
    public PantryItemResponse update(
            Principal principal,
            @PathVariable Long itemId,
            @Valid @RequestBody PantryItemRequest request) {
        return pantryItemService.update(principal.getName(), itemId, request);
    }

    @DeleteMapping("/{itemId}")
    public ResponseEntity<Void> delete(
            Principal principal,
            @PathVariable Long itemId) {
        pantryItemService.delete(principal.getName(), itemId);
        return ResponseEntity.noContent().build();
    }
}
