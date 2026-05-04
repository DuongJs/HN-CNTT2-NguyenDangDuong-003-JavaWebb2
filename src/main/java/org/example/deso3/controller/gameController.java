package org.example.deso3.controller;

import jakarta.validation.Valid;
import org.example.deso3.model.GameItem;
import org.example.deso3.model.Rarity;
import org.example.deso3.service.GameCatalogService;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/game")
public class gameController {

	private final GameCatalogService gameCatalogService;

	public gameController(GameCatalogService gameCatalogService) {
		this.gameCatalogService = gameCatalogService;
	}

	@GetMapping
	public String listGameAssets(@RequestParam(defaultValue = "0") int page,
								@RequestParam(defaultValue = "") String keyword,
								@RequestParam(required = false) Long rarityId,
								Model model) {
		int safePage = Math.max(page, 0);
		int pageSize = 5;

		Page<GameItem> gameItemPage = gameCatalogService.getGameItemsPage(safePage, pageSize, keyword, rarityId);
		if (safePage > 0 && safePage >= gameItemPage.getTotalPages()) {
			safePage = Math.max(gameItemPage.getTotalPages() - 1, 0);
			gameItemPage = gameCatalogService.getGameItemsPage(safePage, pageSize, keyword, rarityId);
		}

		List<Integer> pageNumbers = new ArrayList<>();
		for (int i = 0; i < gameItemPage.getTotalPages(); i++) {
			pageNumbers.add(i);
		}

		model.addAttribute("rarities", gameCatalogService.getAllRarities());
		model.addAttribute("gameItemPage", gameItemPage);
		model.addAttribute("currentPage", safePage);
		model.addAttribute("pageNumbers", pageNumbers);
		model.addAttribute("keyword", keyword);
		model.addAttribute("selectedRarityId", rarityId);
		return "game/list";
	}


	@GetMapping("/item/add")
	public String showAddItemForm(Model model) {
		if (!model.containsAttribute("gameItem")) {
			model.addAttribute("gameItem", new GameItem());
		}
		model.addAttribute("rarities", gameCatalogService.getAllRarities());
		return "game/add-item";
	}

	@PostMapping("/item/add")
	public String addGameItem(@Valid GameItem gameItem, BindingResult bindingResult, Model model) {
		if (bindingResult.hasErrors()) {
			model.addAttribute("rarities", gameCatalogService.getAllRarities());
			return "game/add-item";
		}

		if (gameItem.getRarity() != null && gameItem.getRarity().getId() != null) {
			Long rid = gameItem.getRarity().getId();
			gameCatalogService.findRarityById(rid).ifPresent(gameItem::setRarity);
		} else {
			gameItem.setRarity(null);
		}

		gameCatalogService.saveGameItem(gameItem);
		return "redirect:/game";
	}

	@GetMapping("/item/edit/{id}")
	public String showEditItemForm(@PathVariable Long id, Model model) {
		var opt = gameCatalogService.findGameItemById(id);
		if (opt.isEmpty()) {
			return "redirect:/game";
		}
		model.addAttribute("gameItem", opt.get());
		model.addAttribute("rarities", gameCatalogService.getAllRarities());
		return "game/edit-item";
	}

	@PostMapping("/item/edit/{id}")
	public String editGameItem(@PathVariable Long id, @Valid GameItem gameItem, BindingResult bindingResult, Model model) {
		if (bindingResult.hasErrors()) {
			model.addAttribute("rarities", gameCatalogService.getAllRarities());
			return "game/edit-item";
		}
		// ensure id
		gameItem.setId(id);
		if (gameItem.getRarity() != null && gameItem.getRarity().getId() != null) {
			Long rid = gameItem.getRarity().getId();
			gameCatalogService.findRarityById(rid).ifPresent(gameItem::setRarity);
		} else {
			gameItem.setRarity(null);
		}
		gameCatalogService.saveGameItem(gameItem);
		return "redirect:/game";
	}

	@PostMapping("/item/delete/{id}")
	public String deleteGameItem(@PathVariable Long id) {
		gameCatalogService.deleteGameItemById(id);
		return "redirect:/game";
	}

	@GetMapping("/rarity/edit/{id}")
	public String showEditRarityForm(@PathVariable Long id, Model model) {
		var r = gameCatalogService.findRarityById(id);
		if (r.isEmpty()) {
			return "redirect:/game";
		}
		model.addAttribute("rarity", r.get());
		return "game/edit-rarity";
	}

	@PostMapping("/rarity/edit/{id}")
	public String editRarity(@PathVariable Long id, @Valid Rarity rarity, BindingResult bindingResult, Model model) {
		if (bindingResult.hasErrors()) {
			return "game/edit-rarity";
		}
		rarity.setId(id);
		gameCatalogService.saveRarity(rarity);
		return "redirect:/game";
	}

	@PostMapping("/rarity/delete/{id}")
	public String deleteRarity(@PathVariable Long id) {
		gameCatalogService.deleteRarityById(id);
		return "redirect:/game";
	}

}
