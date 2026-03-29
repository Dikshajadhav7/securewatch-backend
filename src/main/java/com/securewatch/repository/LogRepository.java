package com.securewatch.repository;

import com.securewatch.model.Log;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface LogRepository extends MongoRepository<Log, String>
{
    long countByStatus(String status);
    List<Log> findByIpAddress(String ipAddress);

    List<Log> findByIpAddressAndStatus(String ipAddress, String status);

}