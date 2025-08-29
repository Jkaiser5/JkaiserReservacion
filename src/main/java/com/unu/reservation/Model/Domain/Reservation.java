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
@Table(name = "pa_reservation")

public class Reservation {

    @Id
    @Column(name = "id")
    private UUID id;

    @Column (name = "creation")
    private Data  name;

    @ManyToOne
    @JoinColumn(name = "user_id", referencedColumnName = "id")
    private User user_id;

    @ManyToOne
    @JoinColumn(name="resource_id", referencedColumnName = "id")
    private Resouce resource_id;

    @ManyToOne
    @JoinColumn(name="address_id", referencedColumnName = "id")
    private Address address_id;

}
