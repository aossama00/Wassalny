package com.wassalny.transport;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "TRANSPORT_STOP")
public class TransportStop {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(length = 60)
    private String code;
    @Column(name = "NAME_EN", nullable = false, length = 200)
    private String nameEn;
    @Column(name = "NAME_AR", length = 200)
    private String nameAr;
    @Column(precision = 10, scale = 7)
    private BigDecimal latitude;
    @Column(precision = 10, scale = 7)
    private BigDecimal longitude;
    @Column(nullable = false)
    private Integer active;

    protected TransportStop() {}

    public Long getId() { return id; }
    public String getCode() { return code; }
    public String getNameEn() { return nameEn; }
    public String getNameAr() { return nameAr; }
    public BigDecimal getLatitude() { return latitude; }
    public BigDecimal getLongitude() { return longitude; }
    public boolean isActive() { return active != null && active == 1; }
}
