package com.wellsfargo.project.repositories;

import com.wellsfargo.project.entities.Advisor;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.UUID;

public interface AdvisorRepository extends JpaRepository<Advisor, UUID> {
}