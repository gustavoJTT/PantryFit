package br.com.pantryfit.repository;

import br.com.pantryfit.entity.PantryItem;
import jakarta.persistence.LockModeType;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface PantryItemRepository extends JpaRepository<PantryItem, Long> {
    List<PantryItem> findAllByUserIdOrderByNameAsc(Long userId);

    Optional<PantryItem> findByIdAndUserId(Long id, Long userId);

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("select item from PantryItem item "
            + "where item.id = :itemId and item.user.id = :userId")
    Optional<PantryItem> findOwnedByIdForUpdate(
            @Param("itemId") Long itemId,
            @Param("userId") Long userId);
}
