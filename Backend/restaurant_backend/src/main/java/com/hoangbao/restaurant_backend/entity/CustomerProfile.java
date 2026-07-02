package com.hoangbao.restaurant_backend.entity;

import com.hoangbao.restaurant_backend.enums.MembershipTier;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "customer_profiles")
public class CustomerProfile {
    @Id
    @Column(name = "account_id")
    private Integer id;

    @OneToOne(fetch = FetchType.LAZY)
    @MapsId
    @JoinColumn(name = "account_id")
    private Account account;

    @Column(name = "full_name", nullable = false, length = 100)
    private String fullName;

    @Column(name = "loyalty_points", columnDefinition = "INT DEFAULT 0")
    private int loyaltyPoints = 0;

    @Enumerated(EnumType.STRING)
    @Column(name = "membership_tier", columnDefinition = "ENUM('bronze', 'silver', 'gold', 'diamond') DEFAULT 'bronze'")
    private MembershipTier membershipTier = MembershipTier.bronze;
}