package com.project.managementedc.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.project.managementedc.entity.EchoLog;

public interface EchoLogRepository extends JpaRepository<EchoLog, Long>{
    // EchoLog findById(String id);
}
