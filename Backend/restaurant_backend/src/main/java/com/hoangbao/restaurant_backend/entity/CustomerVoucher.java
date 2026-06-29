package com.hoangbao.restaurant_backend.entity;

import com.hoangbao.restaurant_backend.enums.CustomerVoucherStatus;
import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.List;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@EqualsAndHashCode(of = { "customerVoucherId" })
@Table(name = "customer_vouchers")
public class CustomerVoucher {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "customer_voucher_id")
    private Integer customerVoucherId;

    @ManyToOne
    @JoinColumn(name = "account_id")
    private CustomerProfile account;

    @ManyToOne
    @JoinColumn(name = "voucher_id")
    private Voucher voucher;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private CustomerVoucherStatus status;

    @Column(name = "acquired_at", updatable = false)
    private LocalDateTime acquiredAt;

    @Column(name = "used_at")
    private LocalDateTime usedAt;

    @OneToMany(mappedBy = "customerVoucher")
    private List<Invoice> invoices;
}
