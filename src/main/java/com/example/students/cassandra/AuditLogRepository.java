package com.example.students.cassandra;

import java.util.UUID;

import org.springframework.data.cassandra.repository.CassandraRepository;

public interface AuditLogRepository extends CassandraRepository<AuditLog, UUID> {}
