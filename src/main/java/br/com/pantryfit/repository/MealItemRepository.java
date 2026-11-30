package br.com.pantryfit.repository;

import br.com.pantryfit.entity.MealItem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MealItemRepository extends JpaRepository<MealItem, Long> {
    boolean existsByPantryItemId(Long pantryItemId);
}
