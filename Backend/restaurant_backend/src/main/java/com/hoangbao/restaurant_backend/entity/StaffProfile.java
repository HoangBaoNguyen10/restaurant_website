package com.hoangbao.restaurant_backend.entity;

import com.hoangbao.restaurant_backend.enums.StaffPosition;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@EqualsAndHashCode(of = { "accountId" })
@Table(name = "staff_profiles")
public class StaffProfile {

    @Id
    @Column(name = "account_id")
    private Integer accountId;

    @OneToOne
    @MapsId
    @JoinColumn(name = "account_id")
    private Account account;

    @Column(name = "full_name", nullable = false, length = 100)
    private String fullName;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private StaffPosition position;

    @Column(name = "hire_date", nullable = false)
    private LocalDate hireDate;

    @Column(name = "salary_rate", precision = 10, scale = 2)
    private BigDecimal salaryRate;

    // Bidirectional relationship
    @OneToMany(mappedBy = "account")
    private List<StaffShift> staffShifts;

    @OneToMany(mappedBy = "openedByStaff")
    private List<Order> openedOrders;

    @OneToMany(mappedBy = "updatedByStaff")
    private List<OrderStatusLog> orderStatusLogs;

    @OneToMany(mappedBy = "addedByStaff")
    private List<OrderDetail> addedOrderDetails;
}
