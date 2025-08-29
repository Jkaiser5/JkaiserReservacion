package com.unu.reservation.Model.Domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.*;

import java.util.UUID;

@Builder
@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "pa_reservation")
public class Resouce {

    @Id
    @Column(name = "id")
    private UUID id;

    @Column (name = "item",length = 40, nullable = false)
    private String name;
}
