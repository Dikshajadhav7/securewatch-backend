package com.securewatch.model;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@Document(collection = "blocked_ips")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class BlockedIP {

    @Id
    private String id;

    private String ipAddress;

    private String reason;

    private LocalDateTime blockedAt;
}