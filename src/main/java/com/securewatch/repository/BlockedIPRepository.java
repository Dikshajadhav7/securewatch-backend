package com.securewatch.repository;

import com.securewatch.model.BlockedIP;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.Optional;

public interface BlockedIPRepository extends MongoRepository<BlockedIP, String> {

    Optional<BlockedIP> findByIpAddress(String ipAddress);

}