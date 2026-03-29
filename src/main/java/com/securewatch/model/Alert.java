package com.securewatch.model;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@Document(collection = "alerts")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Alert {

    @Id
    private String id;

    private String type;       // Brute Force / Unauthorized Access
    private String severity;   // LOW MEDIUM HIGH
    private String sourceIp;
    private String description;

    private LocalDateTime timestamp;
}