package com.hoangbao.restaurant_backend.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.util.List;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@EqualsAndHashCode(of = { "areaId" })
@Table(name = "areas")
public class Area {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "area_id")
    private Integer areaId;

    @Column(name = "area_name", nullable = false, unique = true, length = 50)
    private String areaName;

    @Column(name = "surcharge_percent", precision = 5, scale = 2)
    private BigDecimal surchargePercent;

    // Bidirectional relationship
    @OneToMany(mappedBy = "area")
    private List<RestaurantTable> restaurantTables;
}
