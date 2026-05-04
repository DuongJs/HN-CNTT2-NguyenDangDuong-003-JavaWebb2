package org.example.deso3.repository;

import org.example.deso3.model.GameItem;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.jspecify.annotations.NonNull;

public interface GameItemRepository extends JpaRepository<GameItem, Long> {
	@EntityGraph(attributePaths = "rarity")
	@NonNull Page<GameItem> findAll(@NonNull Pageable pageable);

	@EntityGraph(attributePaths = "rarity")
	@NonNull Page<GameItem> findByItemNameContainingIgnoreCase(@NonNull String itemName, @NonNull Pageable pageable);

	@EntityGraph(attributePaths = "rarity")
	@NonNull Page<GameItem> findByRarity_Id(@NonNull Long rarityId, @NonNull Pageable pageable);

	@EntityGraph(attributePaths = "rarity")
	@NonNull Page<GameItem> findByItemNameContainingIgnoreCaseAndRarity_Id(@NonNull String itemName, @NonNull Long rarityId, @NonNull Pageable pageable);
}

