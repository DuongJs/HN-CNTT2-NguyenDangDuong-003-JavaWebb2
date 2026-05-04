package org.example.deso3.model;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "rarity")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

public class Rarity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Tên độ hiếm không được để trống")
    @Size(min = 3, max = 50, message = "Tên độ hiếm phải từ 3-50 ký tự")
    private String name;

    private Double dropRate;

    @OneToMany(mappedBy = "rarity", cascade = CascadeType.REMOVE)
    private List<GameItem> gameItems = new ArrayList<>();

}
