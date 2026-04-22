package com.ahmethakan.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "address")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Address {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "description")
    private String description;


    @OneToOne(mappedBy = "address")
    private Customer customer;
    // ilk one class to dan sonraki one değişkene gider
    // yani 1 address 1 customer a sahip olabilir
    // mapped by ile işaretlenen kısım ilişki sahibi değildir
    // database de o kısım kolon olarak görünmez
    // çift yönlü ilişkilerde mapped by kullanılır
    // address class ı ilişki sahibi değildir.
}
