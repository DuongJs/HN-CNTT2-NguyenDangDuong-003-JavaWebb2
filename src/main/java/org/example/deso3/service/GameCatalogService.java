package org.example.deso3.service;

import org.example.deso3.model.GameItem;
import org.example.deso3.model.Rarity;
import org.example.deso3.repository.GameItemRepository;
import org.example.deso3.repository.RarityRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GameCatalogService {

    private final RarityRepository rarityRepository;
    private final GameItemRepository gameItemRepository;

    public GameCatalogService(RarityRepository rarityRepository, GameItemRepository gameItemRepository) {
        this.rarityRepository = rarityRepository;
        this.gameItemRepository = gameItemRepository;
    }

    public List<Rarity> getAllRarities() {
        return rarityRepository.findAll(Sort.by(Sort.Direction.ASC, "id"));
    }

    public Page<GameItem> getGameItemsPage(int page, int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by(Sort.Direction.ASC, "id"));
        return gameItemRepository.findAll(pageable);
    }

    public Page<GameItem> getGameItemsPage(int page, int size, String keyword, Long rarityId) {
        Pageable pageable = PageRequest.of(page, size, Sort.by(Sort.Direction.ASC, "id"));
        String normalizedKeyword = keyword == null ? "" : keyword.trim();
        boolean hasKeyword = !normalizedKeyword.isEmpty();
        boolean hasRarity = rarityId != null;

        if (hasKeyword && hasRarity) {
            return gameItemRepository.findByItemNameContainingIgnoreCaseAndRarity_Id(normalizedKeyword, rarityId, pageable);
        }
        if (hasKeyword) {
            return gameItemRepository.findByItemNameContainingIgnoreCase(normalizedKeyword, pageable);
        }
        if (hasRarity) {
            return gameItemRepository.findByRarity_Id(rarityId, pageable);
        }
        return gameItemRepository.findAll(pageable);
    }

    public Rarity saveRarity(Rarity rarity) {
        return rarityRepository.save(rarity);
    }

    public GameItem saveGameItem(GameItem gameItem) {
        return gameItemRepository.save(gameItem);
    }

    public java.util.Optional<GameItem> findGameItemById(Long id) {
        return gameItemRepository.findById(id);
    }

    public void deleteGameItemById(Long id) {
        gameItemRepository.deleteById(id);
    }

    public void deleteRarityById(Long id) {
        rarityRepository.deleteById(id);
    }

    public java.util.Optional<Rarity> findRarityById(Long id) {
        return rarityRepository.findById(id);
    }
}









