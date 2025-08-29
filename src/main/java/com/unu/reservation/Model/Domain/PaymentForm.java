package com.unu.reservation.Model.Domain;

import jakarta.persistence.*;
import lombok.*;

import java.util.UUID;
@Builder
@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "pa_paymentForm")

public class PaymentForm {

    @Id
    @Column (name = "id")
    private UUID id;

    @Column(name = "type")
    private String type;

    @Column(name = "value")
    private float value;

    @ManyToOne
    @JoinColumn(name="id_user", referencedColumnName = "id")
    private UUID id_user;

}
