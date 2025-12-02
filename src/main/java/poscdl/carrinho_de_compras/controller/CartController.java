package poscdl.carrinho_de_compras.controller;

import poscdl.carrinho_de_compras.dto.CartItemRequestDTO;
import poscdl.carrinho_de_compras.dto.CartResponseDTO;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import poscdl.carrinho_de_compras.dto.UpdatePaymentTypeRequestDTO;
import poscdl.carrinho_de_compras.service.CartService;

@RestController
@RequestMapping("/carts")
public class CartController {

    private final CartService service;

    public CartController(CartService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<CartResponseDTO> createCart() {
        return ResponseEntity.ok(service.createCart());
    }

    @GetMapping("/{id}")
    public ResponseEntity<CartResponseDTO> getCart(@PathVariable Long id) {
        return ResponseEntity.ok(service.getCart(id));
    }

    @PostMapping("/{id}/items")
    public ResponseEntity<CartResponseDTO> addItem(
            @PathVariable Long id,
            @RequestBody CartItemRequestDTO dto) {
        return ResponseEntity.ok(service.addItem(id, dto));
    }

    @PutMapping("/{id}/items")
    public ResponseEntity<CartResponseDTO> updateItemQuantity(
            @PathVariable Long id,
            @RequestBody CartItemRequestDTO dto) {
        return ResponseEntity.ok(service.updateItemQuantity(id, dto));
    }

    @DeleteMapping("/{id}/items/{productId}")
    public ResponseEntity<CartResponseDTO> removeItem(
            @PathVariable Long id,
            @PathVariable Long productId) {
        return ResponseEntity.ok(service.removeItem(id, productId));
    }

    @PutMapping("/{id}/payment")
    public ResponseEntity<CartResponseDTO> updatePaymentType(
            @PathVariable Long id,
            @RequestBody UpdatePaymentTypeRequestDTO dto) {
        return ResponseEntity.ok(service.updatePaymentType(id, dto));
    }
}