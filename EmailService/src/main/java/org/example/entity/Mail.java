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
@Table(name = "tbl_mail")
public class Mail {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;
    Long authId;
    String mailFrom;
    String mailTo;
    String mailSubject;

    @Column(columnDefinition = "TEXT")
    String text;

    @Builder.Default
    LocalDateTime sentToEmailCreatedDateTime = LocalDateTime.now();
}
