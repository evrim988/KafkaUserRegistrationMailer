package org.example.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "tbl_user")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;
    Long authId;
    String email;
    String name;
    String surname;

    @Builder.Default
    Boolean isActive = true;

    @Builder.Default
    LocalDateTime createdDate = LocalDateTime.now();

    @Builder.Default
    LocalDateTime updatedDate = LocalDateTime.now();
}
