package com.securewatch.model;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "settings")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Settings {

    @Id
    private String id;

    private int maxLoginAttempts;
    private int requestRateLimit;

    private boolean bruteForceDetection;
    private boolean rateLimiting;
    private boolean unauthorizedAccessDetection;
    private boolean geoAnomalyDetection;
}