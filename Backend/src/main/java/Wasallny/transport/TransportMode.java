package com.wassalny.transport;

import jakarta.persistence.*;

@Entity
@Table(name = "TRANSPORT_MODE")
public class TransportMode {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false, unique = true, length = 40)
    private String code;
    @Column(name = "NAME_EN", nullable = false, length = 100)
    private String nameEn;
    @Column(name = "NAME_AR", length = 100)
    private String nameAr;
    @Column(nullable = false)
    private Integer active;

    protected TransportMode() {}

    public Long getId() { return id; }
    public String getCode() { return code; }
    public String getNameEn() { return nameEn; }
    public String getNameAr() { return nameAr; }
    public boolean isActive() { return active != null && active == 1; }
}
