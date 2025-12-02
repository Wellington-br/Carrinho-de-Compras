package poscdl.carrinho_de_compras.repository;

import poscdl.carrinho_de_compras.domain.product.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {
}

