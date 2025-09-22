package com.project.managementedc.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.project.managementedc.entity.TerminalEDC;

public interface TerminalEDCRepository extends JpaRepository<TerminalEDC, Long>{
    boolean existsByTerminalId(String terminalId);
}
