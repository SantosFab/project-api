package dev.fabriciosantos.project_api.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import dev.fabriciosantos.project_api.model.ModelProduction;
import dev.fabriciosantos.project_api.repository.RepositoryProduction;

@RestController
@RequestMapping("/production")
public class ProductionController {

  private final RepositoryProduction repositoryProduction;

  public ProductionController(RepositoryProduction repositoryProduction) {
		this.repositoryProduction = repositoryProduction;
	}

	@GetMapping("/")
  public String getProduction() {
    return "Hello, Production!";
  }

  @PostMapping("/save")
  public ModelProduction save(@RequestBody ModelProduction production) {
    repositoryProduction.save(production);
    System.out.println("Saving production: " + production.toString());
    return production;
  }

}
