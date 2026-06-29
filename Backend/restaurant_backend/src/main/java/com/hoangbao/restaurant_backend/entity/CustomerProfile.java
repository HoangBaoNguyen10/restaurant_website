package com.hoangbao.restaurant_backend.entity;

import com.hoangbao.restaurant_backend.enums.MembershipTier;
import jakarta.persistence.*;
import java.util.List;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@EqualsAndHashCode(of = { "accountId" })
@Table(name = "customer_profiles")
public class CustomerProfile {

    @Id
    @Column(name = "account_id")
    private Integer accountId;

    @OneToOne
    @MapsId
    @JoinColumn(name = "account_id")
    private Account account;

    @Column(name = "full_name", nullable = false, length = 100)
    private String fullName;

    @Column(name = "loyalty_points")
    private Integer loyaltyPoints;

    @Enumerated(EnumType.STRING)
    @Column(name = "membership_tier")
    private MembershipTier membershipTier;

    // Bidirectional relationship
    @OneToMany(mappedBy = "customerAccount")
    private List<Order> orders;

    @OneToMany(mappedBy = "account")
    private List<CustomerVoucher> customerVouchers;

    @OneToMany(mappedBy = "account")
    private List<PointHistory> pointHistories;

}
