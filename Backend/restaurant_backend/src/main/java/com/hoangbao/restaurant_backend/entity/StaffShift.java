package com.hoangbao.restaurant_backend.entity;

import jakarta.persistence.*;
import java.time.LocalDate;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@EqualsAndHashCode(of = { "staffShiftId" })
@Table(name = "staff_shifts", uniqueConstraints = {
        @UniqueConstraint(columnNames = { "account_id", "shift_id", "work_date" })
})
public class StaffShift {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "staff_shift_id")
    private Integer staffShiftId;

    @ManyToOne
    @JoinColumn(name = "account_id", nullable = false)
    private StaffProfile account;

    @ManyToOne
    @JoinColumn(name = "shift_id", nullable = false)
    private Shift shift;

    @Column(name = "work_date", nullable = false)
    private LocalDate workDate;

    @Column(name = "is_present")
    private Boolean isPresent;
}
