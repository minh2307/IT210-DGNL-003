package com.example.it210dgnl003.service.impl;

import com.example.it210dgnl003.model.GameItem;
import com.example.it210dgnl003.repository.GameItemRepository;
import com.example.it210dgnl003.service.IGameItemService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class GameItemServiceImpl implements IGameItemService {
    private final GameItemRepository repo;

    @Override
    public Page<GameItem> findAll(Pageable pageable, String search, Long rarityId) {
        if(search == null){
            search = "";
        }
        return repo.getAllGameItemSearchWithPagination(search, rarityId, pageable);
    }

    @Override
    public GameItem save(GameItem g) {
        return repo.save(g);
    }

    @Override
    public Optional<GameItem> findById(Long id) {
        return repo.findById(id);
    }

    @Override
    public void delete(Long id) {
        repo.deleteById(id);
    }
}
