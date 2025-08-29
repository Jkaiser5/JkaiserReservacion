package com.unu.reservation.Model.Domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.*;

import java.util.UUID;

@Builder
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "pa_customer")
public class Customer {

    @Id
    @Column (name = "id")
    private UUID id;

    @Column(name = "documentType")
    private String documentType;

    @Column(name = "documentNumber")
    private String documentNumber;

    @Column(name = "name")
    private String name;

    @Column(name = "phone")
    private String phone;
}
