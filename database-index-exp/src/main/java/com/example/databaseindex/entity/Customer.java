package com.example.databaseindex.entity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.*;

@Entity
@JsonIgnoreProperties({"hibernateLazyInitializer","handler"})
@Table(
        name = "customers",
        indexes = {
                @Index(name = "idx_email", columnList = "email"),
                @Index(name = "idx_city_status", columnList = "city,status"),
                @Index(name = "idx_username_unique", columnList = "username", unique = true)
        }
)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Customer
{
    @Id
    @GeneratedValue
    private Long id;

    private String name;
    private String email;
    private String city;
    private String status;
    private String username;

}
