package com.wassalny.transport;

import jakarta.persistence.*;

@Entity
@Table(name = "TRANSPORT_ROUTE")
public class TransportRoute {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false, unique = true, length = 60)
    private String code;
    @Column(name = "NAME_EN", nullable = false, length = 200)
    private String nameEn;
    @Column(name = "NAME_AR", length = 200)
    private String nameAr;
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "MODE_ID", nullable = false)
    private TransportMode mode;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "OPERATOR_ID")
    private TransportOperator operator;
    @Column(nullable = false)
    private Integer active;

    protected TransportRoute() {}

    public Long getId() { return id; }
    public String getCode() { return code; }
    public String getNameEn() { return nameEn; }
    public String getNameAr() { return nameAr; }
    public TransportMode getMode() { return mode; }
    public TransportOperator getOperator() { return operator; }
    public boolean isActive() { return active != null && active == 1; }
}
