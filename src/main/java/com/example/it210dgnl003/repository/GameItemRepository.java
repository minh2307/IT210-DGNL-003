package com.example.it210dgnl003.repository;

import com.example.it210dgnl003.model.GameItem;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface GameItemRepository extends JpaRepository<GameItem, Long> {

    @Query("""
    select g from GameItem g
        where (g.itemName like concat('%',:search, '%') 
            or g.gameTitle like concat('%',:search, '%'))
            and (:rarityId is null or g.rarity.id = :rarityId)
    """)
    Page<GameItem> getAllGameItemSearchWithPagination(@Param("search") String search, @Param("rarityId") Long rarityId, Pageable pageable);

}
