package com.example.it210dgnl003.controller;

import com.example.it210dgnl003.model.GameItem;
import com.example.it210dgnl003.service.IGameItemService;
import com.example.it210dgnl003.service.IRarityService;
import com.example.it210dgnl003.service.upload.UploadService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@Controller
@RequiredArgsConstructor
@RequestMapping
public class VirtaulAssetController {
    private final IGameItemService gameItemService;
    private final IRarityService rarityService;
    private final UploadService uploadService;


    @GetMapping
    public String list(
            @RequestParam(name = "search", required = false) String search,
            @RequestParam(name = "rarityId", required = false) Long rarityId,
            @PageableDefault(page = 0, size = 5, sort = "id", direction = Sort.Direction.ASC) Pageable pageable,
            Model model
    ){
        Page<GameItem> gameItems = gameItemService.findAll(pageable, search, rarityId);

        model.addAttribute("page", gameItems.getNumber());
        model.addAttribute("totalPages", gameItems.getTotalPages());
        model.addAttribute("gameItems", gameItems.getContent());
        model.addAttribute("search", search);
        model.addAttribute("rarities", rarityService.findAllRarity());
        model.addAttribute("rarityId", rarityId);

        return "list";
    }

    @GetMapping("/create")
    public String showCreate(Model model){
        model.addAttribute("gameItem", new GameItem());
        model.addAttribute("raities", rarityService.findAllRarity());
        return "form";
    }

    @PostMapping("/save")
    public String save(@Valid @ModelAttribute("gameItem") GameItem gameItem,
                       BindingResult bindingResult, @RequestParam(name = "file") MultipartFile file, Model model){
        if (bindingResult.hasErrors()){
            model.addAttribute("raities", rarityService.findAllRarity());
            return "form";
        }

        if (!file.isEmpty()) {
            String url = uploadService.uploadFile(file);
            gameItem.setItemImage(url);
        }

        gameItemService.save(gameItem);
        return "redirect:/";
    }

    @GetMapping("/edit/{id}")
    public String showEdit(@PathVariable Long id, Model model){
        GameItem gameItem = gameItemService.findById(id).orElse(null);
        if (gameItem == null) {
            return "redirect:/";
        }
        model.addAttribute("gameItem", gameItem);
        model.addAttribute("raities", rarityService.findAllRarity());
        return "form";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id){
        gameItemService.delete(id);
        return "redirect:/";
    }
}
