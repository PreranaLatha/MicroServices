package com.prerana.UserService.Entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Data                       // includes getter, setter, toString, equals, hashCode
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity
@Table(name = "micro_users")   // Make sure table name in DB is exactly micro_users
public class User {

    @Id
    @Column(name = "ID")       // Make sure your DB column name is ID (case-insensitive in MySQL)
    private String userId;

    @Column(name = "NAME", length = 20)
    private String name;

    @Column(name = "EMAIL")
    private String email;

    @Column(name = "ABOUT")
    private String about;

    // Ratings will not be stored in DB, only fetched from Rating Service
    @Transient
    private List<Rating> ratings = new ArrayList<>();
}
