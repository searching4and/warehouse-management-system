package com.wis.stock_service.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "stocks")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Stock {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * ID Product berasal dari Product Service.
     * Tidak ada relasi @ManyToOne karena beda service.
     */
    @Column(nullable = false)
    private Long productId;

    @Column(nullable = false)
    private Integer quantity;
}
