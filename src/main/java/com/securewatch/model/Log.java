package com.securewatch.model;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@Document(collection = "logs")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Log {

    @Id
    private String id;

    private String user;

    private String ipAddress;

    private String endpoint;

    private String status; // SUCCESS / FAIL / DENIED

    private LocalDateTime timestamp;
}