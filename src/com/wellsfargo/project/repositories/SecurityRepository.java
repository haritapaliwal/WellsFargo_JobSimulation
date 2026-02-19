package com.wellsfargo.project.repositories;

import com.wellsfargo.project.entities.Security;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.UUID;

public interface SecurityRepository extends JpaRepository<Security, UUID> {
}