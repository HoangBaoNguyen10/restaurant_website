package com.hoangbao.restaurant_backend.entity;

import com.hoangbao.restaurant_backend.enums.PointActionType;
import jakarta.persistence.*;
import java.time.LocalDateTime;
import org.hibernate.annotations.CreationTimestamp;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@EqualsAndHashCode(of = { "historyId" })
@Table(name = "point_history")
public class PointHistory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "history_id")
    private Integer historyId;

    @ManyToOne
    @JoinColumn(name = "account_id", nullable = false)
    private CustomerProfile account;

    @ManyToOne
    @JoinColumn(name = "order_id")
    private Order order;

    @Column(name = "points_changed", nullable = false)
    private Integer pointsChanged;

    @Enumerated(EnumType.STRING)
    @Column(name = "action_type")
    private PointActionType actionType;

    @Column(length = 255)
    private String description;

    @CreationTimestamp
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;
}
