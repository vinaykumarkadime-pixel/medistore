package com.medistore.medistore.entity;

import java.math.BigDecimal;
import java.time.LocalDate;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "medicine")
@Data
public class Medicine {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    @Column(name = "batch_no")
    private String batchNo;

    private LocalDate expiryDate;

    private BigDecimal price;

    private Integer quantity;
}
