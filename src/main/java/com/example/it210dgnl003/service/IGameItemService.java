package com.example.it210dgnl003.service;

import com.example.it210dgnl003.model.GameItem;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.Optional;

public interface IGameItemService {
    Page<GameItem> findAll(Pageable pageable, String search, Long rarityId);
    GameItem save(GameItem g);
    Optional<GameItem> findById(Long id);
    void delete(Long id);
}
