package poscdl.carrinho_de_compras.service;

import poscdl.carrinho_de_compras.domain.product.Product;
import poscdl.carrinho_de_compras.dto.ProductRequestDTO;
import poscdl.carrinho_de_compras.dto.ProductResponseDTO;
import poscdl.carrinho_de_compras.repository.ProductRepository;
import org.springframework.stereotype.Service;
import poscdl.carrinho_de_compras.dto.ProductResponseDTO;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ProductService {

    private final ProductRepository repository;

    public ProductService(ProductRepository repository) {
        this.repository = repository;
    }

    public ProductResponseDTO create(ProductRequestDTO dto) {
        Product product = new Product(dto.getName(), dto.getDescription(), dto.getPrice());
        product = repository.save(product);
        return toResponseDTO(product);
    }

    public ProductResponseDTO update(Long id, ProductRequestDTO dto) {
        Product product = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));
        product.setName(dto.getName());
        product.setDescription(dto.getDescription());
        product.setPrice(dto.getPrice());
        product = repository.save(product);
        return toResponseDTO(product);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }

    public ProductResponseDTO findById(Long id) {
        return repository.findById(id)
                .map(this::toResponseDTO)
                .orElseThrow(() -> new RuntimeException("Product not found"));
    }

    public List<ProductResponseDTO> findAll() {
        return repository.findAll()
                .stream()
                .map(this::toResponseDTO)
                .collect(Collectors.toList());
    }

    public Product findEntityById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));
    }

    private ProductResponseDTO toResponseDTO(Product product) {
        ProductResponseDTO dto = new ProductResponseDTO();
        dto.setId(product.getId());
        dto.setName(product.getName());
        dto.setDescription(product.getDescription());
        dto.setPrice(product.getPrice());
        return dto;
    }
}