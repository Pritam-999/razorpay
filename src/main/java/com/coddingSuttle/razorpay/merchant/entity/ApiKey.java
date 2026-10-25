package com.coddingSuttle.razorpay.merchant.entity;

import com.coddingSuttle.razorpay.common.enums.Environment;
import jakarta.persistence.*;
import lombok.*;

import java.util.UUID;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Table(name="api_key")
public class ApiKey {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn (name = "merchant_id", nullable = false)
    private Merchant merchant;

    @Column(length = 50,nullable = false)
    private String keyId;


    @Column(length = 200,nullable = false,unique = true)
    private String keySecretHash;


    @Column(length = 200,unique = true)
    private String PreviousKeySecretHash;



    @Enumerated(EnumType.STRING)
    @Column(nullable = false,length = 10)
    private Environment environment;

    @Builder.Default
    @Column(nullable = false)
    private Boolean enabled = true;


    private java.time.LocalDateTime lastUsedAt;
    private java.time.LocalDateTime rotatedAt;
    private java.time.LocalDateTime gracePeriodExpiresAt;
}
