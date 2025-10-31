package com.rentalhive.models.entities;


import com.rentalhive.models.enums.EquipmentCondition;
import com.rentalhive.models.enums.EquipmentFuel;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity
public class Equipment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Digits(integer = 10, fraction = 2, message = "Price must be a numeric value with up to 2 decimal places")
    @PositiveOrZero(message = "Price must be a positive or zero value")
    private Double price;
    private String serialNumber;
    @NotBlank(message = "Name is required")
    private String name;
    private String color;
    private EquipmentCondition vehicleCondition;
    private EquipmentFuel fuel;
    @NotBlank(message = "Description is required")
    @Size(max = 200, message = "Description must not exceed 200 characters")
    private String description;
    @NotNull(message = "Model is required")
    @ManyToOne
    private Model model;
    @CreationTimestamp
    private LocalDateTime createdAt;
    @UpdateTimestamp
    private LocalDateTime modifiedAt;

}
