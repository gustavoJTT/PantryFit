package br.com.pantryfit.repository;

import br.com.pantryfit.entity.StockMovement;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StockMovementRepository extends JpaRepository<StockMovement, Long> {
    List<StockMovement> findAllByPantryItemIdOrderByOccurredAtDescIdDesc(Long pantryItemId);
}
