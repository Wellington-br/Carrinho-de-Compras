package poscdl.carrinho_de_compras.repository;

import poscdl.carrinho_de_compras.domain.cart.Cart;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CartRepository extends JpaRepository<Cart, Long> {
}
