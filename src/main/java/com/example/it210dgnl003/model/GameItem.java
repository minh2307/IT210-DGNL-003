package com.example.it210dgnl003.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.validator.constraints.Length;

import java.time.LocalDate;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
public class GameItem {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Length(min = 5, max = 150, message = "từ 5-150 ký tự")
    private String itemName;
    @NotBlank(message = "Không được để trống")
    private String gameTitle;
    private Double marketPrice;
    @PastOrPresent(message = "Không được là ngày ở tương lai.")
    private LocalDate dropDate;
    private String itemImage;
    @Column(name = "tradeable")
    private boolean tradeable;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "rarity_id")
    private Rarity rarity;


}
