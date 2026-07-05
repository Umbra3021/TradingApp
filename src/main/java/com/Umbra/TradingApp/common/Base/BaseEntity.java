package com.Umbra.TradingApp.common.Base;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.UUID;

@MappedSuperclass
@Getter
@Setter
public class BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;
    private LocalDateTime createdAT;
    private LocalDateTime updatedAT;

    @PrePersist
    protected void onCreate(){
        createdAT = LocalDateTime.now();
        updatedAT = LocalDateTime.now();
    }

    @PreUpdate
    protected void onUpdate(){
        updatedAT = LocalDateTime.now();
    }



}
