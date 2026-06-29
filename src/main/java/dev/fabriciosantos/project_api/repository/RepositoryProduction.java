package dev.fabriciosantos.project_api.repository;

import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import dev.fabriciosantos.project_api.model.ModelProduction;

public interface RepositoryProduction extends JpaRepository<ModelProduction, UUID> {

}
