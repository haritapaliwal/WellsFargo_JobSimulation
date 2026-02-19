package com.wellsfargo.project.repositories;

import com.wellsfargo.project.entities.Portfolio;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.UUID;

public interface PortfolioRepository extends JpaRepository<Portfolio, UUID> {
}