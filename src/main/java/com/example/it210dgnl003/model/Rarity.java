package com.example.it210dgnl003.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.validator.constraints.Length;

import java.util.List;

@Entity
@Table(name = "Rarity")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class Rarity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Length(min = 3, max = 50, message = "Từ 3-50 ký tự")
    private String name;
    private Double dropRate;

    @OneToMany(mappedBy = "rarity", cascade = CascadeType.REMOVE)
    private List<GameItem> gameItems;
}
