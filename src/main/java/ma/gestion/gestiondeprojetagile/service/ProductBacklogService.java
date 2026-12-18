package ma.gestion.gestiondeprojetagile.service;

import ma.gestion.gestiondeprojetagile.dto.requests.ProductBacklogRequest;
import ma.gestion.gestiondeprojetagile.dto.responses.ProductBacklogResponse;

import java.util.List;

public interface ProductBacklogService {
    ProductBacklogResponse create(ProductBacklogRequest request);
    List<ProductBacklogResponse> findAll();
    ProductBacklogResponse findById(Long id);
}