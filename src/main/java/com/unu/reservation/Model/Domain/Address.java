package com.unu.reservation.Model.Domain;

import jakarta.persistence.*;
import lombok.*;
import org.springframework.context.annotation.EnableMBeanExport;

import java.util.UUID;
import java.util.prefs.Preferences;

@Entity
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "pa_Address")
public class Address {

    @Id
    @Column(name="id")
    private UUID id;

    @Column (name = "type")
    private String type;

    @Column(name = "name")
    private String name;

    @Column(name = "primary")
    private String primary;

    @ManyToOne
    @JoinColumn(name="id_user", referencedColumnName = "id")
        private UUID id_user;
}
