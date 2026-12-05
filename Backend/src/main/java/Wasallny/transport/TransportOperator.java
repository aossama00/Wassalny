package com.wassalny.transport;

import jakarta.persistence.*;

@Entity
@Table(name = "TRANSPORT_OPERATOR")
public class TransportOperator {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false, unique = true, length = 40)
    private String code;
    @Column(name = "NAME_EN", nullable = false, length = 150)
    private String nameEn;
    @Column(name = "NAME_AR", length = 150)
    private String nameAr;
    @Column(nullable = false)
    private Integer active;

    protected TransportOperator() {}

    public Long getId() { return id; }
    public String getCode() { return code; }
    public String getNameEn() { return nameEn; }
    public String getNameAr() { return nameAr; }
    public boolean isActive() { return active != null && active == 1; }
}
