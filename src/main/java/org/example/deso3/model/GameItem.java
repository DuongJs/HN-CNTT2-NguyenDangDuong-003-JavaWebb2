package org.example.deso3.model;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Entity
@Table(name = "game_item")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class GameItem {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Tên vật phẩm không được để trống")
    @Size(min = 5, max = 150, message = "Tên vật phẩm phải từ 5-150 ký tự")
    private String itemName;

    @NotBlank(message = "Tựa game không được để trống")
    private String gameTitle;

    private Double marketPrice;

    @PastOrPresent(message = "Ngày nhận không được là ngày tương lai")
    private LocalDate dropDate;

    private String itemImage;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "rarity_id")
    private Rarity rarity;

    private Boolean isTradeable;
}
