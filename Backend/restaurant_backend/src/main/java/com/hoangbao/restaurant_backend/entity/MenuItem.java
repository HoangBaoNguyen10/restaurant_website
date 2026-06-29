package com.hoangbao.restaurant_backend.entity;

import jakarta.persistence.*;
import java.util.List;
import java.math.BigDecimal;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@EqualsAndHashCode(of = { "itemId" })
@Table(name = "menu_items")
public class MenuItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "item_id")
    private Integer itemId;

    @ManyToOne
    @JoinColumn(name = "category_id", nullable = false)
    private Category category;

    @Column(name = "item_name", nullable = false, length = 250)
    private String itemName;

    @Lob
    @Column(name = "description_item")
    private String descriptionItem;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal price;

    @Column(name = "is_available")
    private Boolean isAvailable;

    // Bidirectional relationship
    @OneToMany(mappedBy = "item")
    private List<OrderDetail> orderDetails;
}
