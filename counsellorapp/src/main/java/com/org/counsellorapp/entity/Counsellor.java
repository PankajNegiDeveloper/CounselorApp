package com.org.counsellorapp.entity;

import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(name = "counsellors_tbl")
@Data
public class Counsellor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer counsellorId;

    @Column(name = "name")
    private String counsellorName;
    @Column(name = "email")
    private String counsellorEmail;
    @Column(name = "password")
    private String counsellorPwd;
    @Column(name = "phone")
    private String counsellorPhone;

    @CreationTimestamp
    private LocalDateTime createdAt;

    @UpdateTimestamp
    private LocalDateTime updatedAt;
}
