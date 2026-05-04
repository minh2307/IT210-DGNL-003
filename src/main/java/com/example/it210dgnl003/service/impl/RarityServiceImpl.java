package com.example.it210dgnl003.service.impl;

import com.example.it210dgnl003.model.Rarity;
import com.example.it210dgnl003.repository.RarityRepository;
import com.example.it210dgnl003.service.IRarityService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class RarityServiceImpl implements IRarityService {
    private final RarityRepository rarityRepository;

    @Override
    public List<Rarity> findAllRarity() {
        return rarityRepository.findAll();
    }
}
