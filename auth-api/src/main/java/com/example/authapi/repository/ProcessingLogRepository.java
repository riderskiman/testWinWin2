package com.example.authapi.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.authapi.entity.ProcessingLog;

public interface ProcessingLogRepository
        extends JpaRepository<ProcessingLog, UUID> {
}