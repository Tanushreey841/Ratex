package com.ratex.entity;

import com.ratex.enums.AlertLevel;
import jakarta.persistence.*;
import lombok.*;
import com.ratex.entity.base.BaseEntity;
import java.time.LocalDateTime;

@Entity
@Table(name = "alerts")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Alert extends BaseEntity {



    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private AlertLevel level;

    @Column(nullable = false,length = 200)
    private String title;

    @Column(nullable = false,columnDefinition = "TEXT")
    private String message;

    @Column(nullable = false)
    private boolean resolved=false;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name="user_id")
    private User user;


    private LocalDateTime resolvedAt;


    public void onCreate(){
        createdAt=LocalDateTime.now();
    }

}